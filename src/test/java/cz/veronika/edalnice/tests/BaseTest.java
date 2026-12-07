package cz.veronika.edalnice.tests;

import cz.veronika.edalnice.driver.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

/**
 * Každý test dostane vlastní čistý prohlížeč. ThreadLocal umožňuje
 * bezpečně spouštět testovací třídy paralelně (viz testng.xml).
 */
public abstract class BaseTest {

    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    @BeforeMethod(alwaysRun = true)
    public void startBrowser() {
        DRIVER.set(DriverFactory.create());
    }

    @AfterMethod(alwaysRun = true)
    public void quitBrowser() {
        WebDriver driver = DRIVER.get();
        if (driver != null) {
            driver.quit();
            DRIVER.remove();
        }
    }

    public static WebDriver driver() {
        return DRIVER.get();
    }
}
