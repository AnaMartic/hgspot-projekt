package hr.hgspot.tests;

import hr.hgspot.core.BaseTest;
import hr.hgspot.pages.HeaderComponent;
import hr.hgspot.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class OpenCartTest extends BaseTest {

    @Test
    public void openCart_withoutAddingProduct_shouldOpenCartPage() {
        HomePage home = new HomePage(driver, wait);
        home.open();
        home.acceptCookiesIfPresent();

        HeaderComponent header = new HeaderComponent(driver, wait);

        header.closeModalIfPresent();

        header.openCart();

        String url = driver.getCurrentUrl().toLowerCase();
        Assert.assertTrue(url.contains("kosarica") || url.contains("cart"),
                "Nije otvorena stranica košarice. URL=" + driver.getCurrentUrl());
    }
}
