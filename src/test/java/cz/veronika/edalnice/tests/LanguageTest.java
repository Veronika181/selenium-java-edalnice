package cz.veronika.edalnice.tests;

import static org.testng.Assert.assertEquals;

import cz.veronika.edalnice.pages.HomePage;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LanguageTest extends BaseTest {

    @DataProvider(name = "languages")
    public Object[][] languages() {
        return new Object[][] {{"en"}, {"de"}, {"pl"}};
    }

    @Test(dataProvider = "languages", description = "Přepnutí jazyka webu")
    public void switchLanguage(String code) {
        HomePage home = new HomePage(driver()).open();
        home.switchLanguage(code);

        assertEquals(home.pageLanguage(), code);
    }

    @Test(description = "Anglická verze má anglický nadpis")
    public void englishHeading() {
        HomePage home = new HomePage(driver()).open();
        home.switchLanguage("en");

        assertEquals(home.heading(), "About the Electronic Vignette");
    }
}
