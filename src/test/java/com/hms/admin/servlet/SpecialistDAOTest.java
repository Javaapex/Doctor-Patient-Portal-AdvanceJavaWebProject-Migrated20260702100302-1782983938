package com.hms.admin.servlet;

.hms.admin.servlet;

import com.hms.entity.Specialist;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class SpecialistDAOTest {

    @Mock
    private Connection conn;

    @Mock
    private PreparedStatement pstmt;

    @Mock
    private ResultSet resultSet;

    @InjectMocks
    private SpecialistDAO specialistDAO;

    @BeforeEach
    void setup() {
        when(conn.prepareStatement(anyString())).thenReturn(pstmt);
        when(pstmt.executeQuery()).thenReturn(resultSet);
    }

    @Test
    void testAddSpecialist_SpecialistAdded() {
        SpecialistDAO specialistDAO = new SpecialistDAO(conn);
        String specialistName = "Test Specialist";
        when(resultSet.next()).thenReturn(true);
        when(resultSet.getInt(1)).thenReturn(1);
        when(resultSet.getString(2)).thenReturn(specialistName);
        boolean result = specialistDAO.addSpecialist(specialistName);
        verify(pstmt, times(1)).setString(1, specialistName);
        verify(pstmt, times(1)).executeUpdate();
        assertTrue(result);
    }

    @Test
    void testAddSpecialist_SpecialistNotAdded() {
        SpecialistDAO specialistDAO = new SpecialistDAO(conn);
        String specialistName = null;
        assertThrows(Exception.class, () -> specialistDAO.addSpecialist(specialistName));
    }

    @Test
    void testAddSpecialist_PreparedStatementError() {
        SpecialistDAO specialistDAO = new SpecialistDAO(conn);
        String specialistName = "Test Specialist";
        when(resultSet.next()).thenReturn(true);
        when(resultSet.getInt(1)).thenReturn(1);
        when(resultSet.getString(2)).thenReturn(specialistName);
        doThrow(Exception.class).when(pstmt).executeUpdate();
        boolean result = specialistDAO.addSpecialist(specialistName);
        verify(pstmt, times(1)).setString(1, specialistName);
        assertFalse(result);
    }

    @Test
    void testGetAllSpecialist_SpecialistsRetrieved() {
        SpecialistDAO specialistDAO = new SpecialistDAO(conn);
        List<Specialist> specialists = new ArrayList<>();
        Specialist specialist = new Specialist();
        specialist.setId(1);
        specialist.setSpecialistName("Test Specialist");
        specialists.add(specialist);
        when(resultSet.next()).thenReturn(true).thenReturn(false);
        when(resultSet.getInt(1)).thenReturn(1);
        when(resultSet.getString(2)).thenReturn("Test Specialist");
        List<Specialist> result = specialistDAO.getAllSpecialist();
        assertEquals(specialists, result);
    }

    @Test
    void testGetAllSpecialist_NoSpecialistsRetrieved() {
        SpecialistDAO specialistDAO = new SpecialistDAO(conn);
        List<Specialist> specialists = new ArrayList<>();
        when(resultSet.next()).thenReturn(false);
        List<Specialist> result = specialistDAO.getAllSpecialist();
        assertTrue(result.isEmpty());
    }

    @Test
    void testGetAllSpecialist_ResultSetError() {
        SpecialistDAO specialistDAO = new SpecialistDAO(conn);
        List<Specialist> specialists = new ArrayList<>();
        doThrow(Exception.class).when(pstmt).executeQuery();
        List<Specialist> result = specialistDAO.getAllSpecialist();
        assertTrue(result.isEmpty());
    }
}