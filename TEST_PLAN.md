# Test Plan — SauceDemo Login — Selenium Cucumber BDD

## 1. Objective
Validate SauceDemo login functionality with automated Web UI BDD functional automation (Selenium + Cucumber + JUnit 5) tests, catching regressions early and giving fast, repeatable feedback on every change.

## 2. Scope
**In scope:** Valid login, invalid password, locked-out user, error messages, products landing
**Out of scope:** production data, payment transactions with real money, performance/load testing, security penetration testing, third-party integrations beyond the demo app.

## 3. Test approach
- Page Object / screen-object pattern; tests contain assertions only, locators live in page classes.
- Data-driven where useful; independent tests (no order dependency); setup/teardown via base class/hooks.
- Smoke suite for every commit, full regression nightly / before release.
- Screenshots/logs captured on failure; HTML reports archived per run.

## 4. Test types
Web UI BDD functional automation (Selenium + Cucumber + JUnit 5): functional positive/negative, boundary, usability of error messages, regression.

## 5. Environment
Chrome/Firefox/Edge, SauceDemo public site, Java 17/Maven
- Java 17, Maven 3.9+, Git. Test data: public demo accounts only, no real customer data.

## 6. Entry / exit criteria
**Entry:** Site reachable, demo users standard_user/locked_out_user available
**Exit:** All scenarios pass, HTML/JSON Cucumber report generated, screenshot attached on failure

## 7. Defect management
Log defects with steps, expected vs actual, screenshot/log, severity (Blocker/Critical/Major/Minor). Retest fix + regression around the fix before closure. No open Blocker/Critical at release.

## 8. Risks & mitigation
- Demo data resets: use only documented demo users.
- Locator changes: data-test/id locators centralised in page objects.
- Flakiness: explicit waits in page objects, no hard sleeps.

## 9. Deliverables
Automated suite in this repo, test execution report, defect log, this test plan.

## 10. Schedule (sample)
Day 1: setup + smoke. Day 2-3: functional coverage. Day 4: negative/boundary + stabilise flaky tests. Day 5: regression run + report.
