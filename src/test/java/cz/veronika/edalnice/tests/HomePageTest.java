package cz.veronika.edalnice.tests;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import cz.veronika.edalnice.pages.HomePage;
import cz.veronika.edalnice.pages.PurchasePage;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class HomePageTest extends BaseTest {

    @Test(groups = "smoke", description = "Hlavní stránka se načte se správným nadpisem")
    public void homePageLoads() {
        HomePage home = new HomePage(driver()).open();

        assertTrue(home.title().contains("eDalnice"), "Titulek stránky: " + home.title());
        assertEquals(home.heading(), "Elektronická dálniční známka");
    }

    @Test(groups = "smoke", description = "E-shop nabízí čtyři typy známek")
    public void fourVignetteTypesAreOffered() {
        HomePage home = new HomePage(driver()).open();

        assertEquals(home.vignetteTiles().size(), 4);
    }

    @Test(description = "Tlačítko Koupit známku otevře průvodce nákupem")
    public void buyButtonOpensPurchase() {
        PurchasePage purchase = new HomePage(driver()).open().clickBuy();

        assertEquals(purchase.heading(), "Informace o vozidle");
    }

    @DataProvider(name = "infoPages")
    public Object[][] infoPages() {
        return new Object[][] {
            {"/cs/kontakty", "Kontakty"},
            {"/cs/kde-plati", "Mapa zpoplatněných úseků"},
            {"/cs/otazky-a-odpovedi", "Otázky a odpovědi"},
        };
    }

    @Test(dataProvider = "infoPages", description = "Informační stránky se načtou")
    public void infoPagesLoad(String path, String expectedHeading) {
        HomePage page = new HomePage(driver()).open(path);

        assertTrue(page.heading().contains(expectedHeading),
                path + " má nadpis „" + page.heading() + "“");
    }
}
