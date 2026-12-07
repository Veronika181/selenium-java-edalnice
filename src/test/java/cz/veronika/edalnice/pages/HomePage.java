package cz.veronika.edalnice.pages;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

/** Hlavní stránka: nabídka známek, ověření platnosti a přepínání jazyka. */
public class HomePage extends BasePage {

    private static final By BUY_BUTTON = By.xpath("//header//a[normalize-space()='Koupit známku']");
    private static final By VIGNETTE_TILES = By.cssSelector("main a[href*='jednoduchy-nakup?chargeTypeId=']");

    private static final By VALIDITY_SECTION = By.id("validity-section");
    private static final By PLATE_INPUT = By.cssSelector("#validity-section [data-testid='form-licensePlate']");
    private static final By VALIDITY_SUBMIT = By.cssSelector("[data-testid='btn-validity-check-submit']");

    private static final By LANG_TOGGLE = By.cssSelector("[data-testid='lang-switcher-toggle']");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    @Override
    protected String path() {
        return "/cs";
    }

    public HomePage open() {
        openPath(path());
        return this;
    }

    /** Otevře libovolnou informační stránku webu, např. "/cs/kontakty". */
    public HomePage open(String path) {
        openPath(path);
        return this;
    }

    public List<WebElement> vignetteTiles() {
        find(VIGNETTE_TILES);
        return driver.findElements(VIGNETTE_TILES);
    }

    public PurchasePage clickBuy() {
        click(BUY_BUTTON);
        wait.until(ExpectedConditions.urlContains("/cs/jednoduchy-nakup"));
        return new PurchasePage(driver);
    }

    public void submitValidityCheck() {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center', behavior: 'instant'});", find(VALIDITY_SECTION));
        click(VALIDITY_SUBMIT);
    }

    public boolean plateInputIsInvalid() {
        return "true".equals(find(PLATE_INPUT).getDomAttribute("aria-invalid"));
    }

    public void switchLanguage(String code) {
        click(LANG_TOGGLE);
        click(By.cssSelector("[data-testid='lang-option-" + code + "']"));
        wait.until(ExpectedConditions.urlContains("/" + code));
    }

    public String pageLanguage() {
        return driver.findElement(By.tagName("html")).getDomAttribute("lang");
    }
}
