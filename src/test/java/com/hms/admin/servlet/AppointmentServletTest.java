package com.hms.admin.servlet;

.hms.admin.servlet;

import com.hms.dao.AppointmentDAO;
import com.hms.db.DBConnection;
import com.hms.entity.Appointment;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AppointmentServletTest {

    @Mock
    private AppointmentDAO appointmentDAO;

    @Mock
    private DBConnection dbConnection;

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @Mock
    private HttpSession session;

    @InjectMocks
    private AppointmentServlet appointmentServlet;

    @BeforeEach
    public void setup() {
        when(dbConnection.getConn()).thenReturn(null);
        when(request.getParameter("userId")).thenReturn("1");
        when(request.getParameter("fullName")).thenReturn("John Doe");
        when(request.getParameter("gender")).thenReturn("Male");
        when(request.getParameter("age")).thenReturn("30");
        when(request.getParameter("appointmentDate")).thenReturn("2022-01-01");
        when(request.getParameter("email")).thenReturn("john.doe@example.com");
        when(request.getParameter("phone")).thenReturn("1234567890");
        when(request.getParameter("diseases")).thenReturn("Disease 1");
        when(request.getParameter("doctorNameSelect")).thenReturn("1");
        when(request.getParameter("address")).thenReturn("Address 1");
        when(request.getSession()).thenReturn(session);
        when(response.sendRedirect(anyString())).thenReturn(null);
    }

    @Test
    public void testDoPost_WithValidInput() throws ServletException, IOException {
        Appointment appointment = new Appointment(1, "John Doe", "Male", "30", "2022-01-01", "john.doe@example.com", "1234567890", "Disease 1", 1, "Address 1", "Pending");
        when(appointmentDAO.addAppointment(any(Appointment.class))).thenReturn(true);
        appointmentServlet.doPost(request, response);
        verify(session).setAttribute("successMsg", "Appointment is recorded Successfully.");
        verify(response).sendRedirect("user_appointment.jsp");
    }

    @Test
    public void testDoPost_WithInvalidInput() throws ServletException, IOException {
        Appointment appointment = new Appointment(1, "John Doe", "Male", "30", "2022-01-01", "john.doe@example.com", "1234567890", "Disease 1", 1, "Address 1", "Pending");
        when(appointmentDAO.addAppointment(any(Appointment.class))).thenReturn(false);
        appointmentServlet.doPost(request, response);
        verify(session).setAttribute("errorMsg", "Something went wrong on server!");
        verify(response).sendRedirect("user_appointment.jsp");
    }

    @Test
    public void testDoPost_WithNullUserId() throws ServletException, IOException {
        when(request.getParameter("userId")).thenReturn(null);
        assertThrows(NumberFormatException.class, () -> appointmentServlet.doPost(request, response));
    }

    @Test
    public void testDoPost_WithNullFullName() throws ServletException, IOException {
        when(request.getParameter("fullName")).thenReturn(null);
        appointmentServlet.doPost(request, response);
        verify(session).setAttribute("errorMsg", "Something went wrong on server!");
        verify(response).sendRedirect("user_appointment.jsp");
    }

    @Test
    public void testDoPost_WithEmptyDiseases() throws ServletException, IOException {
        when(request.getParameter("diseases")).thenReturn("");
        appointmentServlet.doPost(request, response);
        verify(session).setAttribute("errorMsg", "Something went wrong on server!");
        verify(response).sendRedirect("user_appointment.jsp");
    }

    @Test
    public void testDoPost_WithInvalidDoctorId() throws ServletException, IOException {
        when(request.getParameter("doctorNameSelect")).thenReturn("abc");
        assertThrows(NumberFormatException.class, () -> appointmentServlet.doPost(request, response));
    }

    @Test
    public void testDoPost_WithInvalidAddress() throws ServletException, IOException {
        when(request.getParameter("address")).thenReturn("abc");
        appointmentServlet.doPost(request, response);
        verify(session).setAttribute("errorMsg", "Something went wrong on server!");
        verify(response).sendRedirect("user_appointment.jsp");
    }
}