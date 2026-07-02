package com.hms.admin.servlet;

.hms.admin.servlet;

import com.hms.entity.User;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.STRICT_STUBS)
public class AdminLoginServletTest {

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @InjectMocks
    private AdminLoginServlet servlet;

    @BeforeEach
    public void setup() {
        when(request.getParameter("email")).thenReturn("admin@gmail.com");
        when(request.getParameter("password")).thenReturn("admin");
        when(request.getSession()).thenReturn(new HttpSessionMock());
    }

    @Test
    public void testDoPost_AdminLoginSuccess() throws ServletException, IOException {
        servlet.doPost(request, response);
        verify(response, times(1)).sendRedirect("admin/index.jsp");
        verify(request.getSession(), times(1)).setAttribute(anyString(), any(User.class));
    }

    @Test
    public void testDoPost_AdminLoginFailure() throws ServletException, IOException {
        when(request.getParameter("email")).thenReturn("wrong@gmail.com");
        servlet.doPost(request, response);
        verify(response, times(1)).sendRedirect("admin_login.jsp");
        verify(request.getSession(), times(1)).setAttribute(anyString(), anyString());
    }

    @Test
    public void testDoPost_NullEmail() throws ServletException, IOException {
        when(request.getParameter("email")).thenReturn(null);
        assertThrows(NullPointerException.class, () -> servlet.doPost(request, response));
    }

    @Test
    public void testDoPost_NullPassword() throws ServletException, IOException {
        when(request.getParameter("password")).thenReturn(null);
        assertThrows(NullPointerException.class, () -> servlet.doPost(request, response));
    }

    @Test
    public void testDoPost_EmptyEmail() throws ServletException, IOException {
        when(request.getParameter("email")).thenReturn("");
        assertThrows(NullPointerException.class, () -> servlet.doPost(request, response));
    }

    @Test
    public void testDoPost_EmptyPassword() throws ServletException, IOException {
        when(request.getParameter("password")).thenReturn("");
        assertThrows(NullPointerException.class, () -> servlet.doPost(request, response));
    }

    @Test
    public void testDoPost_AdminLoginWithException() throws ServletException, IOException {
        when(request.getParameter("email")).thenReturn("admin@gmail.com");
        when(request.getParameter("password")).thenReturn("wrong");
        when(request.getSession()).thenThrow(new RuntimeException("Test exception"));
        assertThrows(RuntimeException.class, () -> servlet.doPost(request, response));
    }
}

class HttpSessionMock implements HttpSession {
    @Override
    public Object getAttribute(String name) {
        return null;
    }

    @Override
    public void setAttribute(String name, Object value) {

    }

    @Override
    public void removeAttribute(String name) {

    }

    @Override
    public Object getValue(String name) {
        return null;
    }

    @Override
    public void putValue(String name, Object value) {

    }

    @Override
    public void removeValue(String name) {

    }

    @Override
    public long getCreationTime() {
        return 0;
    }

    @Override
    public String getId() {
        return null;
    }

    @Override
    public long getLastAccessedTime() {
        return 0;
    }

    @Override
    public ServletContext getServletContext() {
        return null;
    }

    @Override
    public void setMaxInactiveInterval(int interval) {

    }

    @Override
    public int getMaxInactiveInterval() {
        return 0;
    }

    @Override
    public HttpSessionContext getSessionContext() {
        return null;
    }

    @Override
    public Object getAttributeNames() {
        return null;
    }

    @Override
    public String[] getValueNames() {
        return new String[0];
    }
}