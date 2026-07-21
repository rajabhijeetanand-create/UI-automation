# UI Automation Framework (Java + Selenium + TestNG)

Reusable UI test automation framework using the **Page Object Model** design
pattern, with **Extent Spark HTML reporting**, logging, and CI/CD.

Target demo apps (both public):

- [the-internet.herokuapp.com/login](https://the-internet.herokuapp.com/login) for login tests
- [opensource-demo.orangehrmlive.com](https://opensource-demo.orangehrmlive.com/) for dashboard and search tests

## Tech stack

| Piece | Choice |
|---|---|
| Language | Java 17+ |
| UI automation | Selenium 4 (Selenium Manager auto-downloads chromedriver) |
| Test runner | TestNG (suite defined in `testng.xml`) |
| Design pattern | Page Object Model |
| Reporting | ExtentReports 5 with ExtentSparkReporter (HTML) |
| Logging | Log4j2 (console + `reports/execution.log`) |
| Build | Maven (wrapper included: `./mvnw`) |
| CI | GitHub Actions |

## Project structure

```
src/main/java/com/qa/framework/
  core/DriverFactory.java        one WebDriver per thread, headless config
  core/ConfigReader.java         config.properties + -D overrides
  pages/BasePage.java            explicit waits, type/click/text helpers
  pages/theinternet/             LoginPage, SecureAreaPage
  pages/orangehrm/               OrangeLoginPage, DashboardPage
  reporting/ExtentManager.java   Extent Spark report setup
  reporting/ExtentTestNGListener.java  results + failure screenshots into the report
src/test/java/com/qa/tests/
  BaseTest.java                  browser lifecycle per test
  login/LoginTests.java          3 login tests
  search/SearchTests.java        3 OrangeHRM tests (login + search)
src/main/resources/config.properties   URLs, demo credentials, headless flag
testng.xml                       suite + listener wiring
ci/                              pipeline documentation
.github/workflows/ui-tests.yml   active CI pipeline
docs/                            framework design notes
```

## Prerequisites

- Java 17 or newer (`java -version`)
- Google Chrome installed
- Maven is optional: the Maven Wrapper (`./mvnw`) downloads it automatically

## How to run

```bash
./mvnw test                      # macOS / Linux (headless by default)
mvnw.cmd test                    # Windows

./mvnw test -Dheadless=false     # watch the browser
```

The first run downloads all dependencies automatically from Maven Central.

## Reports

- **Extent Spark HTML report**: `reports/extent-spark-report.html` (open in a browser).
  Failures include the stack trace and a screenshot.
- Execution log: `reports/execution.log`
- TestNG/surefire results: `target/surefire-reports/`

## Test cases

| # | Test | Steps | Expected |
|---|------|-------|----------|
| 1 | Valid login | Open /login, submit tomsmith / SuperSecretPassword! | URL /secure, heading "Secure Area", success flash |
| 2 | Invalid login | Submit wrong credentials | Stays on /login, flash "Your username is invalid!" |
| 3 | Logout | Log in, click Logout | Back on /login with logout flash |
| 4 | OrangeHRM valid login | Submit Admin / admin123 | URL /dashboard, header "Dashboard" |
| 5 | OrangeHRM invalid login | Submit wrong credentials | Alert "Invalid credentials" |
| 6 | Sidebar search | Log in, type "Admin" in menu search | Exactly one menu item: "Admin" |

Credentials in `config.properties` are the public demo credentials published
by the demo sites. Real credentials must come from environment variables or a
secret manager, never from committed files.

## CI/CD

`.github/workflows/ui-tests.yml` runs on every push and pull request:
checkout, set up JDK 17 with Maven cache, run tests in headless Chrome, and
upload the Extent Spark report and surefire results as artifacts (even on
failure). See [ci/README.md](ci/README.md).
