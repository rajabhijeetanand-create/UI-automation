# CI Pipeline

GitHub Actions only reads workflows from `.github/workflows/`, so the active
pipeline lives at [`.github/workflows/ui-tests.yml`](../.github/workflows/ui-tests.yml).
This folder documents it.

## Trigger

- Every push to `main`
- Every pull request targeting `main`
- Manual run via the Actions tab (`workflow_dispatch`)

## Steps

1. Checkout the repository
2. Set up Temurin JDK 17 with Maven dependency cache
3. `mvn -B test` runs the TestNG suite in headless Chrome
   (GitHub's ubuntu runners ship with Chrome; Selenium Manager fetches the driver)
4. Upload the Extent Spark HTML report (`reports/`) as an artifact, even on failure
5. Upload surefire results (`target/surefire-reports/`) as an artifact

## Reading the report

Open the workflow run page, download the `extent-spark-report` artifact,
unzip it, and open `extent-spark-report.html` in a browser.
