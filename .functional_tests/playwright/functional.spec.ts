import { test, expect } from '@playwright/test';

const baseUrl = process.env.BASE_URL || 'http://localhost:56048';

test('UI route /admin/doctor.jsp loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/admin/doctor.jsp`, { waitUntil: 'networkidle', timeout: 15000 });
  if (response.status() >= 400) {
    console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  }
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  // Verify it's the migrated application shell
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /admin/edit_doctor.jsp loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/admin/edit_doctor.jsp`, { waitUntil: 'networkidle', timeout: 15000 });
  if (response.status() >= 400) {
    console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  }
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  // Verify it's the migrated application shell
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /admin/index.jsp loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/admin/index.jsp`, { waitUntil: 'networkidle', timeout: 15000 });
  if (response.status() >= 400) {
    console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  }
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  // Verify it's the migrated application shell
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /admin/patient.jsp loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/admin/patient.jsp`, { waitUntil: 'networkidle', timeout: 15000 });
  if (response.status() >= 400) {
    console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  }
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  // Verify it's the migrated application shell
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /admin/view_doctor.jsp loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/admin/view_doctor.jsp`, { waitUntil: 'networkidle', timeout: 15000 });
  if (response.status() >= 400) {
    console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  }
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  // Verify it's the migrated application shell
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /admin_login.jsp loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/admin_login.jsp`, { waitUntil: 'networkidle', timeout: 15000 });
  if (response.status() >= 400) {
    console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  }
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  // Verify it's the migrated application shell
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /change_password.jsp loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/change_password.jsp`, { waitUntil: 'networkidle', timeout: 15000 });
  if (response.status() >= 400) {
    console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  }
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  // Verify it's the migrated application shell
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /doctor/comment.jsp loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/doctor/comment.jsp`, { waitUntil: 'networkidle', timeout: 15000 });
  if (response.status() >= 400) {
    console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  }
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  // Verify it's the migrated application shell
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /doctor/edit_profile.jsp loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/doctor/edit_profile.jsp`, { waitUntil: 'networkidle', timeout: 15000 });
  if (response.status() >= 400) {
    console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  }
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  // Verify it's the migrated application shell
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /doctor/index.jsp loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/doctor/index.jsp`, { waitUntil: 'networkidle', timeout: 15000 });
  if (response.status() >= 400) {
    console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  }
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  // Verify it's the migrated application shell
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /doctor/patient.jsp loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/doctor/patient.jsp`, { waitUntil: 'networkidle', timeout: 15000 });
  if (response.status() >= 400) {
    console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  }
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  // Verify it's the migrated application shell
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /doctor_login.jsp loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/doctor_login.jsp`, { waitUntil: 'networkidle', timeout: 15000 });
  if (response.status() >= 400) {
    console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  }
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  // Verify it's the migrated application shell
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /index.jsp loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/index.jsp`, { waitUntil: 'networkidle', timeout: 15000 });
  if (response.status() >= 400) {
    console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  }
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  // Verify it's the migrated application shell
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /signup.jsp loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/signup.jsp`, { waitUntil: 'networkidle', timeout: 15000 });
  if (response.status() >= 400) {
    console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  }
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  // Verify it's the migrated application shell
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /user_appointment.jsp loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/user_appointment.jsp`, { waitUntil: 'networkidle', timeout: 15000 });
  if (response.status() >= 400) {
    console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  }
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  // Verify it's the migrated application shell
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /user_login.jsp loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/user_login.jsp`, { waitUntil: 'networkidle', timeout: 15000 });
  if (response.status() >= 400) {
    console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  }
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  // Verify it's the migrated application shell
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /view_appointment.jsp loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/view_appointment.jsp`, { waitUntil: 'networkidle', timeout: 15000 });
  if (response.status() >= 400) {
    console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  }
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  // Verify it's the migrated application shell
  await expect(page.locator('body')).toBeVisible();
});
