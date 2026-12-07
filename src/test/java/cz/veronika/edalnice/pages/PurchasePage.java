package cz.veronika.edalnice.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * První krok jednoduchého nákupu: informace o vozidle.
 * Testy nikdy nepokračují za tento krok, protože jde o produkční e-shop.
 */
public class PurchasePage extends BasePage {

    private static final By PLATE = By.cssSelector("[data-testid='form-licensePlate']");
    private static final By PLATE_CONFIRM = By.cssSelector("[data-testid='form-licensePlateConfirmation']");
    private static final By NEXT = By.cssSelector("[data-testid='btn-wizard-next']");
    private static final By STEPS = By.cssSelector("nav[aria-label='Průvodce kroky'] [role='img']");

    public PurchasePage(WebDriver driver) {
        super(driver);
    }

    @Override
    protected String path() {
        return "/cs/jednoduchy-nakup";
    }

    public PurchasePage open() {
        openPath(path());
        return this;
    }

    public PurchasePage typePlate(String plate) {
        type(PLATE, plate);
        return this;
    }

    public PurchasePage fillPlates(String plate, String confirmation) {
        type(PLATE, plate);
        type(PLATE_CONFIRM, confirmation);
        return this;
    }

    public String plateValue() {
        return find(PLATE).getDomProperty("value");
    }

    public void clickNext() {
        click(NEXT);
    }

    public int stepCount() {
        find(STEPS);
        return driver.findElements(STEPS).size();
    }
}
