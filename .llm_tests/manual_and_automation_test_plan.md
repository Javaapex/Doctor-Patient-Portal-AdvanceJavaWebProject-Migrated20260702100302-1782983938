**Test Plan for Migrated Java Project**
=====================================

### Unit Test Inventory

| Class/Function | Description | Expected Result |
| --- | --- | --- |
| `AdminLoginServlet` | `doPost` method | Successful login for admin user |
| `AdminLoginServlet` | `doPost` method | Failed login for non-admin user |
| `AdminLogoutServlet` | `doGet` method | Successful logout for admin user |
| `Appointment` | Constructor | No errors thrown |
| `Appointment` | Setter/Getter methods | Correct values set/get |

### Automated Test Plan

#### Integration/API Checks

*   Verify that `AdminLoginServlet` and `AdminLogoutServlet` work together correctly
*   Verify that `Appointment` class is correctly serialized and deserialized

#### Regression Suite

*   Run existing unit tests to ensure no regressions
*   Run integration tests to ensure no regressions

### Manual Test Cases

#### Top User Flows

| Test Case | Steps | Expected Result |
| --- | --- | --- |
| Login as Admin | 1. Navigate to admin login page 2. Enter admin credentials 3. Click login button | Successful login and redirect to admin dashboard |
| Login as Non-Admin | 1. Navigate to admin login page 2. Enter non-admin credentials 3. Click login button | Failed login and display error message |
| Logout as Admin | 1. Navigate to admin dashboard 2. Click logout button | Successful logout and redirect to login page |
| View Appointments | 1. Navigate to admin dashboard 2. Click view appointments button | Display list of appointments |

### Version-Migration Focus

*   Tests likely to break due to dependency/runtime version changes:
    *   `AdminLoginServlet` and `AdminLogoutServlet` may break due to changes in servlet API
    *   `Appointment` class may break due to changes in serialization/deserialization
    *   Tests that use deprecated APIs may break due to removal of deprecated APIs