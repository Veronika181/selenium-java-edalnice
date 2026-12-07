package cz.veronika.edalnice.tests;

import static org.testng.Assert.assertTrue;

import cz.veronika.edalnice.pages.HomePage;
import org.testng.annotations.Test;

public class ValidityCheckTest extends BaseTest {

    @Test(description = "Ověření platnosti s prázdnou SPZ ukáže chybu")
    public void emptyPlateShowsValidationError() {
        HomePage home = new HomePage(driver()).open();
        home.submitValidityCheck();

        assertTrue(home.formMessages().contains("Zadejte SPZ"), "Hlášky: " + home.formMessages());
        assertTrue(home.plateInputIsInvalid(), "Pole SPZ má být označené jako neplatné");
    }
}
