package hr.hgspot.tests;

import hr.hgspot.core.BaseTest;
import hr.hgspot.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomeSmokeTest extends BaseTest {

    @Test
    public void homePage_shouldLoad() {
        HomePage home = new HomePage(driver, wait);
        home.open();
        home.acceptCookiesIfPresent();

        Assert.assertTrue(home.isLoaded(), "Home page se nije učitala (title je prazan)");
    }
}
