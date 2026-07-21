# Framework Design

## Layers

```
src/test/java  -> WHAT to verify: TestNG tests with assertions only
src/main/java  -> HOW to interact: page objects, driver, config, reporting
config.properties -> WHERE to run: URLs, credentials, headless flag
```

## Page Object Model

- Every page is one class under `framework/pages/`.
- Locators are private fields; actions are public methods.
- Tests never touch `By` locators or raw waits. A UI change means editing
  one page class, not every test.
- `BasePage` gives every page explicit-wait helpers (`type`, `click`,
  `textOf`, `waitForVisible`) and a named logger.

## Driver management

- `DriverFactory` holds one WebDriver per thread (`ThreadLocal`), so the
  framework is ready for parallel runs.
- Selenium Manager (built into Selenium 4.6+) downloads the matching
  chromedriver automatically. No manual driver files.
- Headless mode is on by default and switchable with `-Dheadless=false`.

## Reporting and logging

- `ExtentTestNGListener` (wired in `testng.xml`) pushes every result into an
  Extent Spark HTML report. On failure it attaches a screenshot taken from
  the live driver.
- Log4j2 writes timestamped steps to the console and `reports/execution.log`.

## Stability choices

- Tests run sequentially (see `testng.xml`) because both target sites are
  shared public demo instances that slow down under parallel logins.
- Explicit waits everywhere; implicit wait is 0 to avoid mixed-wait bugs.
- A fresh browser per test method keeps tests independent.

## Adding a new test

1. Add a page class under `framework/pages/<site>/` if the page is new.
2. Add the test class under `src/test/java/com/qa/tests/<feature>/`,
   extending `BaseTest`.
3. Register the class in `testng.xml`.
4. Run `./mvnw test` locally, then push. CI runs it automatically.
