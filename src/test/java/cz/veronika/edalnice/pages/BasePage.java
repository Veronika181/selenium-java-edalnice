package cz.veronika.edalnice.pages;

import cz.veronika.edalnice.config.Config;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/** Společné akce pro všechny stránky: navigace, explicitní čekání, cookies lišta. */
public abstract class BasePage {

    private static final By COOKIES_DECLINE = By.xpath("//button[normalize-space()='Odmítnout']");
    private static final By HEADING = By.tagName("h1");
    private static final By FORM_MESSAGES = By.cssSelector("main form [data-slot='form-message']");

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /** Cesta stránky relativně k base URL, např. "/cs". */
    protected abstract String path();

    protected void openPath(String path) {
        driver.get(Config.baseUrl() + path);
        declineCookies();
    }

    /** Odmítne nepovinné cookies, pokud se lišta zobrazí. */
    protected void declineCookies() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.elementToBeClickable(COOKIES_DECLINE))
                    .click();
            wait.until(ExpectedConditions.invisibilityOfElementLocated(COOKIES_DECLINE));
        } catch (TimeoutException e) {
            // lišta se nezobrazila
        }
    }

    protected WebElement find(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void click(By locator) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        // Okamžitý posun doprostřed okna, aby prvek nepřekrývala hlavička ani patička.
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center', behavior: 'instant'});", element);
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    protected void type(By locator, String text) {
        WebElement field = find(locator);
        field.clear();
        field.sendKeys(text);
    }

    public String heading() {
        return find(HEADING).getText();
    }

    public String title() {
        return driver.getTitle();
    }

    /** Texty chybových hlášek formuláře, jakmile se nějaká zobrazí. */
    public List<String> formMessages() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(FORM_MESSAGES));
        return driver.findElements(FORM_MESSAGES).stream()
                .map(WebElement::getText)
                .filter(text -> !text.isBlank())
                .toList();
    }
}
