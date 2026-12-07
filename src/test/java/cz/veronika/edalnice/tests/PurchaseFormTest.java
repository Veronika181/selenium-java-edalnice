package cz.veronika.edalnice.tests;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import cz.veronika.edalnice.pages.PurchasePage;
import java.util.List;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

/** Validace prvního kroku nákupu. Testy nikdy neodešlou platné údaje. */
public class PurchaseFormTest extends BaseTest {

    private static final String FORMAT_ERROR =
            "Zadejte čísla a písmena, bez mezer, pomlček, diakritiky a speciálních znaků.";

    @Test(description = "Průvodce nákupem má pět kroků")
    public void wizardHasFiveSteps() {
        PurchasePage purchase = new PurchasePage(driver()).open();

        assertEquals(purchase.heading(), "Informace o vozidle");
        assertEquals(purchase.stepCount(), 5);
    }

    @Test(description = "Prázdné SPZ ukážou chybu formátu u obou polí")
    public void emptyPlatesShowFormatError() {
        PurchasePage purchase = new PurchasePage(driver()).open();
        purchase.clickNext();

        List<String> messages = purchase.formMessages();
        // Formulář může ukázat i další hlášky (např. k jiným polím), proto počítáme jen tu naši.
        long formatErrors = messages.stream().filter(FORMAT_ERROR::equals).count();
        assertEquals(formatErrors, 2L, "Hlášky: " + messages);
    }

    @Test(description = "Rozdílné SPZ ukážou chybu neshody")
    public void differentPlatesShowMismatchError() {
        // 1P35010 je ukázkový vzor, který e-shop sám zobrazuje v nápovědě.
        PurchasePage purchase = new PurchasePage(driver()).open()
                .fillPlates("1P35010", "1P35011");
        purchase.clickNext();

        assertTrue(purchase.formMessages().contains("SPZ se neshodují."),
                "Hlášky: " + purchase.formMessages());
    }

    @DataProvider(name = "platesToNormalize")
    public Object[][] platesToNormalize() {
        return new Object[][] {{"1P-35 010"}, {"1p35010"}, {" 1P 35010 "}};
    }

    @Test(dataProvider = "platesToNormalize",
            description = "Pole SPZ odstraní mezery a pomlčky a převede písmena na velká")
    public void plateInputIsNormalized(String typed) {
        // Záměrně neklikáme na Pokračovat: e-shop by SPZ hledal v registru vozidel.
        PurchasePage purchase = new PurchasePage(driver()).open().typePlate(typed);

        assertEquals(purchase.plateValue(), "1P35010");
    }
}
