package cz.veronika.edalnice.driver;

import cz.veronika.edalnice.config.Config;
import java.net.MalformedURLException;
import java.net.URI;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

/**
 * Vytváří prohlížeč podle nastavení. Lokálně stáhne ovladač (chromedriver, msedgedriver,
 * geckodriver) Selenium Manager automaticky. Když je nastavené {@code gridUrl},
 * prohlížeč se spustí na Selenium Gridu (viz docker-compose.yml).
 */
public final class DriverFactory {

    private DriverFactory() {
    }

    public static WebDriver create() {
        Capabilities options = switch (Config.browser()) {
            case "chrome" -> chromeOptions();
            case "edge" -> edgeOptions();
            case "firefox" -> firefoxOptions();
            default -> throw new IllegalArgumentException("Nepodporovaný prohlížeč: " + Config.browser());
        };

        if (!Config.gridUrl().isEmpty()) {
            return remote(options);
        }
        return switch (options) {
            case ChromeOptions chrome -> new ChromeDriver(chrome);
            case EdgeOptions edge -> new EdgeDriver(edge);
            case FirefoxOptions firefox -> new FirefoxDriver(firefox);
            default -> throw new IllegalStateException("Neznámé nastavení prohlížeče: " + options);
        };
    }

    private static WebDriver remote(Capabilities options) {
        try {
            return new RemoteWebDriver(URI.create(Config.gridUrl()).toURL(), options);
        } catch (MalformedURLException | IllegalArgumentException e) {
            throw new IllegalArgumentException("Neplatná adresa Gridu: " + Config.gridUrl(), e);
        }
    }

    private static ChromeOptions chromeOptions() {
        ChromeOptions options = new ChromeOptions();
        if (Config.headless()) {
            options.addArguments("--headless=new");
        }
        options.addArguments("--window-size=1366,900");
        return options;
    }

    private static EdgeOptions edgeOptions() {
        EdgeOptions options = new EdgeOptions();
        if (Config.headless()) {
            options.addArguments("--headless=new");
        }
        options.addArguments("--window-size=1366,900");
        return options;
    }

    private static FirefoxOptions firefoxOptions() {
        FirefoxOptions options = new FirefoxOptions();
        if (Config.headless()) {
            options.addArguments("-headless");
        }
        options.addArguments("--width=1366", "--height=900");
        return options;
    }
}
