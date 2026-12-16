# Selenium + Java + TestNG tests for eDálnice

[![Selenium tests](https://github.com/Veronika181/selenium-java-edalnice/actions/workflows/tests.yml/badge.svg)](https://github.com/Veronika181/selenium-java-edalnice/actions/workflows/tests.yml)

![Allure report: 17 tests, 100 % passed](docs/images/allure-report.png)

Automated UI tests for [edalnice.gov.cz](https://edalnice.gov.cz), the official Czech e-shop for electronic motorway vignettes. Written in **Java 21** with **Selenium WebDriver 4**, **TestNG**, **Allure** and **Maven**, using the Page Object Model. Tests run in CI in Chrome on every push and weekly to catch changes on the site, and in parallel on a **Selenium Grid in Docker** (Chrome and Edge nodes). Firefox can be run from the Actions tab (the site tends to stop responding to headless Firefox).

📊 **Latest test report:** [veronika181.github.io/selenium-java-edalnice](https://veronika181.github.io/selenium-java-edalnice/) (Allure, published by CI after every run on `main`, with screenshots of failures)

The same scenarios in Python + pytest: [AutomationTesting_OwnProject](https://github.com/Veronika181/AutomationTesting_OwnProject).

## What is tested

| Test class | Scenarios |
|---|---|
| `HomePageTest` | Home page loads, four vignette types are offered, "Buy" opens the purchase wizard, info pages load (data provider) |
| `ValidityCheckTest` | Validity check with an empty licence plate shows a validation error |
| `LanguageTest` | Switching to English, German and Polish (data provider), English heading |
| `PurchaseFormTest` | Wizard has 5 steps, empty and mismatched plates show errors, the plate field strips spaces and dashes and uppercases letters |

**The tests are read-only.** The site is a production government e-shop, so they never go past the first step of the purchase and never submit a real licence plate (the shop would look it up in the vehicle registry).

## Project structure

```
src/test/java/cz/veronika/edalnice/
  config/Config.java             # base URL, browser, headless from system properties
  driver/DriverFactory.java      # Chrome / Edge / Firefox, local or on Selenium Grid
  pages/                         # Page Objects: BasePage, HomePage, PurchasePage
  tests/                         # BaseTest (ThreadLocal driver) and test classes
  utils/ScreenshotListener.java  # screenshot on failure -> Allure report + target/screenshots/
testng.xml                       # suite, parallel execution by class
docker-compose.yml               # Selenium Grid: hub + Chrome, Edge and Firefox nodes
.github/workflows/tests.yml      # CI: local Chrome + Grid (Chrome, Edge), weekly schedule
```

Design choices:

- **Page Object Model** with a shared `BasePage`. Tests read like scenarios.
- **Stable locators:** `data-testid` attributes and visible text, no absolute XPaths.
- **Explicit waits only.** No `Thread.sleep`, no implicit waits.
- **Parallel and isolated:** each test gets a fresh browser through a `ThreadLocal` driver; classes run in parallel.
- **Local or remote:** the same tests run on a local browser or on Selenium Grid (`RemoteWebDriver`) just by setting `-DgridUrl`.
- **Data-driven tests** with TestNG `@DataProvider`.
- **Screenshot on failure** via an Allure lifecycle hook: attached to the failed test in the Allure report and uploaded as a CI artifact.

## Running the tests

Requires JDK 21+, Maven and Chrome, Edge or Firefox.

```
mvn test                                  # headless Chrome
mvn test -Dheadless=false                 # show the browser window
mvn test -Dbrowser=firefox                # Firefox (or -Dbrowser=edge)
mvn test -Dtest=PurchaseFormTest          # one test class
mvn allure:report                         # HTML report in target/site/allure-maven-plugin
```

Reports: `target/surefire-reports/` (open `index.html`).

### On Selenium Grid (Docker)

No local browser needed, only Docker:

```
docker compose up -d                                        # hub + Chrome, Edge, Firefox nodes
mvn test -DgridUrl=http://localhost:4444 -Dbrowser=edge     # run the suite on the Grid
docker compose down
```

The Grid dashboard at http://localhost:4444/ui shows the running sessions (with a live view of the browser).

## Author

Veronika Ondrušová · QA Engineer · [LinkedIn](https://www.linkedin.com/in/veronika-ondrusova/) · [Portfolio](https://veronika181.github.io/)
