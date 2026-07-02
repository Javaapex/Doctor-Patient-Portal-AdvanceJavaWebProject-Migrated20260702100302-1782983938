# Instructions

- Following Playwright test failed.
- Explain why, be concise, respect Playwright best practices.
- Provide a snippet of code with the fix, if possible.

# Test info

- Name: functional.spec.ts >> UI route /doctor/edit_profile.jsp loads
- Location: functional.spec.ts:101:5

# Error details

```
TypeError: _test.test.get is not a function
```

# Page snapshot

```yaml
- generic [active] [ref=e1]:
  - heading "HTTP ERROR 503 Service Unavailable" [level=2] [ref=e2]
  - table [ref=e3]:
    - rowgroup [ref=e4]:
      - 'row "URI: /doctor/edit_profile.jsp" [ref=e5]':
        - rowheader "URI:" [ref=e6]
        - cell "/doctor/edit_profile.jsp" [ref=e7]
      - 'row "STATUS: 503" [ref=e8]':
        - rowheader "STATUS:" [ref=e9]
        - cell "503" [ref=e10]
      - 'row "MESSAGE: Service Unavailable" [ref=e11]':
        - rowheader "MESSAGE:" [ref=e12]
        - cell "Service Unavailable" [ref=e13]
      - 'row "SERVLET: -" [ref=e14]':
        - rowheader "SERVLET:" [ref=e15]
        - cell "-" [ref=e16]
  - separator [ref=e17]
  - link "Powered by Jetty:// 9.4.53.v20231009" [ref=e18] [cursor=pointer]:
    - /url: https://eclipse.org/jetty
  - separator [ref=e19]
```

# Test source

```ts
  4   | 
  5   | test('UI route /admin/doctor.jsp loads', async ({ page }) => {
  6   |   const response = await page.goto(`${baseUrl}/admin/doctor.jsp`, { waitUntil: 'networkidle', timeout: 15000 });
  7   |   if (response.status() >= 400) {
  8   |     console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  9   |   }
  10  |   expect(response.status()).toBeLessThan(400);
  11  |   const content = await page.content();
  12  |   expect(content).not.toContain('Service Unavailable');
  13  |   expect(content).not.toContain('Error 503');
  14  |   // Verify it's the migrated application shell
  15  |   await expect(page.locator('body')).toBeVisible();
  16  | });
  17  | test('UI route /admin/edit_doctor.jsp loads', async ({ page }) => {
  18  |   const response = await page.goto(`${baseUrl}/admin/edit_doctor.jsp`, { waitUntil: 'networkidle', timeout: 15000 });
  19  |   if (response.status() >= 400) {
  20  |     console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  21  |   }
  22  |   expect(response.status()).toBeLessThan(400);
  23  |   const content = await page.content();
  24  |   expect(content).not.toContain('Service Unavailable');
  25  |   expect(content).not.toContain('Error 503');
  26  |   // Verify it's the migrated application shell
  27  |   await expect(page.locator('body')).toBeVisible();
  28  | });
  29  | test('UI route /admin/index.jsp loads', async ({ page }) => {
  30  |   const response = await page.goto(`${baseUrl}/admin/index.jsp`, { waitUntil: 'networkidle', timeout: 15000 });
  31  |   if (response.status() >= 400) {
  32  |     console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  33  |   }
  34  |   expect(response.status()).toBeLessThan(400);
  35  |   const content = await page.content();
  36  |   expect(content).not.toContain('Service Unavailable');
  37  |   expect(content).not.toContain('Error 503');
  38  |   // Verify it's the migrated application shell
  39  |   await expect(page.locator('body')).toBeVisible();
  40  | });
  41  | test('UI route /admin/patient.jsp loads', async ({ page }) => {
  42  |   const response = await page.goto(`${baseUrl}/admin/patient.jsp`, { waitUntil: 'networkidle', timeout: 15000 });
  43  |   if (response.status() >= 400) {
  44  |     console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  45  |   }
  46  |   expect(response.status()).toBeLessThan(400);
  47  |   const content = await page.content();
  48  |   expect(content).not.toContain('Service Unavailable');
  49  |   expect(content).not.toContain('Error 503');
  50  |   // Verify it's the migrated application shell
  51  |   await expect(page.locator('body')).toBeVisible();
  52  | });
  53  | test('UI route /admin/view_doctor.jsp loads', async ({ page }) => {
  54  |   const response = await page.goto(`${baseUrl}/admin/view_doctor.jsp`, { waitUntil: 'networkidle', timeout: 15000 });
  55  |   if (response.status() >= 400) {
  56  |     console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  57  |   }
  58  |   expect(response.status()).toBeLessThan(400);
  59  |   const content = await page.content();
  60  |   expect(content).not.toContain('Service Unavailable');
  61  |   expect(content).not.toContain('Error 503');
  62  |   // Verify it's the migrated application shell
  63  |   await expect(page.locator('body')).toBeVisible();
  64  | });
  65  | test('UI route /admin_login.jsp loads', async ({ page }) => {
  66  |   const response = await page.goto(`${baseUrl}/admin_login.jsp`, { waitUntil: 'networkidle', timeout: 15000 });
  67  |   if (response.status() >= 400) {
  68  |     console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  69  |   }
  70  |   expect(response.status()).toBeLessThan(400);
  71  |   const content = await page.content();
  72  |   expect(content).not.toContain('Service Unavailable');
  73  |   expect(content).not.toContain('Error 503');
  74  |   // Verify it's the migrated application shell
  75  |   await expect(page.locator('body')).toBeVisible();
  76  | });
  77  | test('UI route /change_password.jsp loads', async ({ page }) => {
  78  |   const response = await page.goto(`${baseUrl}/change_password.jsp`, { waitUntil: 'networkidle', timeout: 15000 });
  79  |   if (response.status() >= 400) {
  80  |     console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  81  |   }
  82  |   expect(response.status()).toBeLessThan(400);
  83  |   const content = await page.content();
  84  |   expect(content).not.toContain('Service Unavailable');
  85  |   expect(content).not.toContain('Error 503');
  86  |   // Verify it's the migrated application shell
  87  |   await expect(page.locator('body')).toBeVisible();
  88  | });
  89  | test('UI route /doctor/comment.jsp loads', async ({ page }) => {
  90  |   const response = await page.goto(`${baseUrl}/doctor/comment.jsp`, { waitUntil: 'networkidle', timeout: 15000 });
  91  |   if (response.status() >= 400) {
  92  |     console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  93  |   }
  94  |   expect(response.status()).toBeLessThan(400);
  95  |   const content = await page.content();
  96  |   expect(content).not.toContain('Service Unavailable');
  97  |   expect(content).not.toContain('Error 503');
  98  |   // Verify it's the migrated application shell
  99  |   await expect(page.locator('body')).toBeVisible();
  100 | });
  101 | test('UI route /doctor/edit_profile.jsp loads', async ({ page }) => {
  102 |   const response = await page.goto(`${baseUrl}/doctor/edit_profile.jsp`, { waitUntil: 'networkidle', timeout: 15000 });
  103 |   if (response.status() >= 400) {
> 104 |     console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
      |                                   ^ TypeError: _test.test.get is not a function
  105 |   }
  106 |   expect(response.status()).toBeLessThan(400);
  107 |   const content = await page.content();
  108 |   expect(content).not.toContain('Service Unavailable');
  109 |   expect(content).not.toContain('Error 503');
  110 |   // Verify it's the migrated application shell
  111 |   await expect(page.locator('body')).toBeVisible();
  112 | });
  113 | test('UI route /doctor/index.jsp loads', async ({ page }) => {
  114 |   const response = await page.goto(`${baseUrl}/doctor/index.jsp`, { waitUntil: 'networkidle', timeout: 15000 });
  115 |   if (response.status() >= 400) {
  116 |     console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  117 |   }
  118 |   expect(response.status()).toBeLessThan(400);
  119 |   const content = await page.content();
  120 |   expect(content).not.toContain('Service Unavailable');
  121 |   expect(content).not.toContain('Error 503');
  122 |   // Verify it's the migrated application shell
  123 |   await expect(page.locator('body')).toBeVisible();
  124 | });
  125 | test('UI route /doctor/patient.jsp loads', async ({ page }) => {
  126 |   const response = await page.goto(`${baseUrl}/doctor/patient.jsp`, { waitUntil: 'networkidle', timeout: 15000 });
  127 |   if (response.status() >= 400) {
  128 |     console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  129 |   }
  130 |   expect(response.status()).toBeLessThan(400);
  131 |   const content = await page.content();
  132 |   expect(content).not.toContain('Service Unavailable');
  133 |   expect(content).not.toContain('Error 503');
  134 |   // Verify it's the migrated application shell
  135 |   await expect(page.locator('body')).toBeVisible();
  136 | });
  137 | test('UI route /doctor_login.jsp loads', async ({ page }) => {
  138 |   const response = await page.goto(`${baseUrl}/doctor_login.jsp`, { waitUntil: 'networkidle', timeout: 15000 });
  139 |   if (response.status() >= 400) {
  140 |     console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  141 |   }
  142 |   expect(response.status()).toBeLessThan(400);
  143 |   const content = await page.content();
  144 |   expect(content).not.toContain('Service Unavailable');
  145 |   expect(content).not.toContain('Error 503');
  146 |   // Verify it's the migrated application shell
  147 |   await expect(page.locator('body')).toBeVisible();
  148 | });
  149 | test('UI route /index.jsp loads', async ({ page }) => {
  150 |   const response = await page.goto(`${baseUrl}/index.jsp`, { waitUntil: 'networkidle', timeout: 15000 });
  151 |   if (response.status() >= 400) {
  152 |     console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  153 |   }
  154 |   expect(response.status()).toBeLessThan(400);
  155 |   const content = await page.content();
  156 |   expect(content).not.toContain('Service Unavailable');
  157 |   expect(content).not.toContain('Error 503');
  158 |   // Verify it's the migrated application shell
  159 |   await expect(page.locator('body')).toBeVisible();
  160 | });
  161 | test('UI route /signup.jsp loads', async ({ page }) => {
  162 |   const response = await page.goto(`${baseUrl}/signup.jsp`, { waitUntil: 'networkidle', timeout: 15000 });
  163 |   if (response.status() >= 400) {
  164 |     console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  165 |   }
  166 |   expect(response.status()).toBeLessThan(400);
  167 |   const content = await page.content();
  168 |   expect(content).not.toContain('Service Unavailable');
  169 |   expect(content).not.toContain('Error 503');
  170 |   // Verify it's the migrated application shell
  171 |   await expect(page.locator('body')).toBeVisible();
  172 | });
  173 | test('UI route /user_appointment.jsp loads', async ({ page }) => {
  174 |   const response = await page.goto(`${baseUrl}/user_appointment.jsp`, { waitUntil: 'networkidle', timeout: 15000 });
  175 |   if (response.status() >= 400) {
  176 |     console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  177 |   }
  178 |   expect(response.status()).toBeLessThan(400);
  179 |   const content = await page.content();
  180 |   expect(content).not.toContain('Service Unavailable');
  181 |   expect(content).not.toContain('Error 503');
  182 |   // Verify it's the migrated application shell
  183 |   await expect(page.locator('body')).toBeVisible();
  184 | });
  185 | test('UI route /user_login.jsp loads', async ({ page }) => {
  186 |   const response = await page.goto(`${baseUrl}/user_login.jsp`, { waitUntil: 'networkidle', timeout: 15000 });
  187 |   if (response.status() >= 400) {
  188 |     console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  189 |   }
  190 |   expect(response.status()).toBeLessThan(400);
  191 |   const content = await page.content();
  192 |   expect(content).not.toContain('Service Unavailable');
  193 |   expect(content).not.toContain('Error 503');
  194 |   // Verify it's the migrated application shell
  195 |   await expect(page.locator('body')).toBeVisible();
  196 | });
  197 | test('UI route /view_appointment.jsp loads', async ({ page }) => {
  198 |   const response = await page.goto(`${baseUrl}/view_appointment.jsp`, { waitUntil: 'networkidle', timeout: 15000 });
  199 |   if (response.status() >= 400) {
  200 |     console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  201 |   }
  202 |   expect(response.status()).toBeLessThan(400);
  203 |   const content = await page.content();
  204 |   expect(content).not.toContain('Service Unavailable');
```