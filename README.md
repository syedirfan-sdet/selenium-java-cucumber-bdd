# Selenium Java Cucumber BDD Framework

A simple, clean test automation framework built with **Selenium WebDriver, Java 17, Cucumber (BDD) and JUnit 5**, using the Page Object Model.

Built by [Syed Irfan](https://github.com/syedirfan-sdet) — Senior QA Automation Engineer / SDET (Banking & Payments).

## Tech stack
- Java 17
- Selenium WebDriver 4 (Selenium Manager handles drivers — no manual driver download)
- Cucumber 7 (Gherkin feature files, step definitions, hooks)
- JUnit Platform Suite runner
- Maven

## Project structure
```
src/test/java/com/syedirfan/
  runner/   RunCucumberTest.java     # JUnit suite runner + Cucumber options
  steps/    LoginSteps.java          # Step definitions (Given/When/Then)
  pages/    LoginPage.java           # Page Object (locators + actions)
            ProductsPage.java
  hooks/    Hooks.java               # Browser setup/teardown, screenshot on failure
  utils/    DriverFactory.java       # ThreadLocal WebDriver, browser config
            ConfigReader.java        # Reads config.properties / system properties
src/test/resources/
  features/ login.feature            # BDD scenarios
  config/   config.properties       # base.url, browser, headless
```

## Sample scenarios (SauceDemo)
- Successful login with valid credentials
- Login rejected with invalid password
- Login rejected for locked-out user

## Prerequisites
- JDK 17+
- Maven 3.9+
- Chrome (default) or Firefox/Edge

## How to run
```bash
mvn test
```
Run only smoke tests:
```bash
mvn test -Dcucumber.filter.tags="@smoke"
```
Run headless / different browser:
```bash
mvn test -Dheadless=true -Dbrowser=firefox
```
HTML report is generated at `target/cucumber-report.html`.

## Configuration
Edit `src/test/resources/config/config.properties`, or override any value with `-Dkey=value`:
```properties
base.url=https://www.saucedemo.com/
browser=chrome
headless=false
implicit.wait.seconds=5
```

## Design notes
- **BDD first:** behaviour is described in plain-English Gherkin; step definitions stay thin and delegate to page objects.
- **Page Object Model:** locators live in page classes only — steps never touch raw locators.
- **Hooks:** browser starts before each scenario, quits after, and attaches a screenshot to the report on failure.
- **ThreadLocal driver:** safe for parallel execution when the suite grows.

## Roadmap
- [ ] Playwright + TypeScript version of this framework
- [ ] API testing layer (REST Assured)
- [ ] CI with GitHub Actions
- [ ] Allure reporting
