# FT Jumia Task: Jumia Egypt registration and cart automation

[![UI tests](https://github.com/momagdinayel/FT_JumiaTask/actions/workflows/tests.yml/badge.svg)](https://github.com/momagdinayel/FT_JumiaTask/actions/workflows/tests.yml)
![Java](https://img.shields.io/badge/Java-21-007396?logo=openjdk&logoColor=white)
![Selenium](https://img.shields.io/badge/Selenium-4.55-43B02A?logo=selenium&logoColor=white)
![Cucumber](https://img.shields.io/badge/Cucumber-8.1-23D96C?logo=cucumber&logoColor=white)
![TestNG](https://img.shields.io/badge/TestNG-runner-FF7F00)

A BDD UI test suite for [jumia.com.eg](https://www.jumia.com.eg/). It registers a new customer account through the multi-step sign-up flow, then logs in, adds two Bakery products to the cart and checks that the cart subtotal equals the sum of the item prices.

It started as a hiring assessment. The Maven project lives in [`JavaWithSeleniumTaskJumia/`](JavaWithSeleniumTaskJumia).

## What it covers

| # | Scenario | Steps and checks |
|---|----------|------------------|
| 1 | Register with valid data ([`F01_Register.feature`](JavaWithSeleniumTaskJumia/src/main/resources/features/F01_Register.feature)) | Account → Sign in, enter email, check the email shown on the next step, set password, name and phone, gender and birth date, accept the terms; expects "Your account has been created!" with the first name |
| 2 | Login and cart subtotal ([`F02_Login.feature`](JavaWithSeleniumTaskJumia/src/main/resources/features/F02_Login.feature)) | Log in with email and password, hover **Supermarket** → **Bakery**, add two products (checks the "Product added successfully" toast), open the cart, check both product names and that the subtotal equals the sum of the item prices |

## Tech stack

- **Selenium 4** with **Selenium Manager**, so no driver binaries or WebDriverManager are needed
- **Cucumber 8** (Gherkin) run through **TestNG** (`AbstractTestNGCucumberTests`)
- **Page Object Model** (`P01_RegisterPage`, `P02_LoginPage`) on a shared `BasePage` with explicit-wait helpers
- **Firefox** (default) or **Chrome**, chosen with `-Dbrowser`, headed or headless
- **Datafaker** for random test data (`FakerUtils`)
- Reports: the Cucumber HTML / JSON / JUnit outputs and **masterthought cucumber-reporting**
- **GitHub Actions** CI

## Project structure

```
JavaWithSeleniumTaskJumia
├── pom.xml
└── src
    ├── main/resources/features/        # Gherkin feature files
    └── test/java/org/example
        ├── Pages/                      # BasePage + page objects
        ├── Runner/Runner.java          # Cucumber + TestNG runner and report plugins
        ├── StepDefinition/             # Step definitions and Hooks (browser lifecycle)
        └── Utils/                      # Datafaker and number-parsing helpers
docs/                                   # 2022 setup screenshots and a sample report
```

## Run it

You need JDK 21+, Maven 3.9+ and Firefox or Google Chrome.

```bash
cd JavaWithSeleniumTaskJumia

# headed Firefox (the original default)
mvn clean verify

# Chrome instead of Firefox
mvn clean verify -Dbrowser=chrome

# headless
mvn clean verify -Dbrowser=chrome -Dheadless=true

# dry run: checks every Gherkin step is bound to a step definition, no browser needed
mvn clean verify -Dcucumber.execution.dry-run=true
```

Surefire runs with `testFailureIgnore=true`, so `BUILD SUCCESS` does not mean the scenarios passed. Check `target/surefire-reports/` or the HTML report.

## Reports

| Report | Location (under `JavaWithSeleniumTaskJumia/`) |
|--------|----------|
| Cucumber HTML (masterthought) | `target/cucumberReports/reports/cucumber-html-reports/overview-features.html` |
| Cucumber built-in HTML | `target/cucumberReports/cucumber-pretty.html` |
| Cucumber JSON / JUnit XML | `target/cucumberReports/cucumber-TestReport.json`, `target/cucumberReports/cukes.xml` |

On CI, the reports are uploaded as the **test-reports** artifact of each run.

## Notes and known limitations

- **jumia.com.eg now blocks automated browsers.** As of 2026-12 the site sits behind a Cloudflare bot check. With headless Chrome, the sign-in page returns the "Performing security verification" challenge, so the email field is never found. With headed Chrome, the email page loads, but submitting it leads to the same challenge. Both scenarios therefore fail against the live site. They are kept unchanged as a record of the original task.
- Because of that, **CI does not run the live scenarios**. It compiles the project and runs a Cucumber dry run that checks every step in both feature files is bound to a step definition. The workflow still runs weekly, so a change in the code shows up there.
- The registration scenario uses a fixed email address. Even without the bot check it can only succeed once per address, so change the email in `F01_Register.feature` before running it again.
- [`docs/screenshots/`](docs/screenshots) holds the original 2022 environment-setup screenshots (JDK/Maven paths, IntelliJ Cucumber plugin, dependency pages). [`docs/report/`](docs/report) holds a sample masterthought report page and screenshot from that time.

## Changelog

- **2026-12**: modernized to Java 21 (from 8), Selenium 4.55, Cucumber 8.1 and TestNG 7.13. WebDriverManager and the committed `chromedriver.exe` / `msedgedriver.exe` were replaced by Selenium Manager. Added `-Dbrowser=chrome|firefox` and `-Dheadless=true`. Removed the conflicting JUnit `@RunWith` from the TestNG runner. Replaced the abandoned javafaker with Datafaker. Fixed sleeps became explicit waits, and the newsletter pop-up is now closed when it is shown. Added GitHub Actions CI, stopped committing `target/`, and moved the screenshots to `docs/`.
- **2023-11**: first version uploaded (assessment submission).
