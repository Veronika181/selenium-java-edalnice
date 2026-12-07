package cz.veronika.edalnice.driver;

import cz.veronika.edalnice.config.Config;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

/**
 * Vytváří prohlížeč podle nastavení. Ovladač (chromedriver, geckodriver)
 * stáhne Selenium Manager automaticky.
 */
public final class DriverFactory {

    private DriverFactory() {
    }

    public static WebDriver create() {
        return switch (Config.browser()) {
            case "firefox" -> createFirefox();
            case "chrome" -> createChrome();
            default -> throw new IllegalArgumentException("Nepodporovaný prohlížeč: " + Config.browser());
        };
    }

    private static WebDriver createChrome() {
        ChromeOptions options = new ChromeOptions();
        if (Config.headless()) {
            options.addArguments("--headless=new");
        }
        options.addArguments("--window-size=1366,900");
        return new ChromeDriver(options);
    }

    private static WebDriver createFirefox() {
        FirefoxOptions options = new FirefoxOptions();
        if (Config.headless()) {
            options.addArguments("-headless");
        }
        options.addArguments("--width=1366", "--height=900");
        return new FirefoxDriver(options);
    }
}
