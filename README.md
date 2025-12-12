# OrangeHRM Parallel Framework (Data-driven + Jira + Zip)

## What is included
- Selenium Java + TestNG parallel framework
- Data-driven tests: CSV, Excel (XLSX) and JSON examples
- Jira integration: automatically creates issue for failed tests (configure jira.properties)
- ExtentReports and screenshots
- Docker Compose for Selenium Grid (optional)
- Jenkinsfile example

## How to run
1. Update `config.properties` and `jira.properties` with correct values (Jira requires email + API token).
2. To run tests:
   - `mvn test`
3. Reports:
   - `reports/ExtentReport.html`
   - Screenshots in `reports/screenshots`

