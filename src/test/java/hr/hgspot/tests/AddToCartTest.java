package hr.hgspot.tests;

import hr.hgspot.core.BaseTest;
import hr.hgspot.pages.HeaderComponent;
import hr.hgspot.pages.HomePage;
import hr.hgspot.pages.ProductPage;
import hr.hgspot.pages.SearchResultsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AddToCartTest extends BaseTest {

    @Test
    public void addProductToCart_thenOpenCart() {
        HomePage home = new HomePage(driver, wait);
        home.open();
        home.acceptCookiesIfPresent();
        home.typeInSearch("laptop");

        SearchResultsPage results = new SearchResultsPage(driver, wait);
        Assert.assertTrue(results.hasResults(), "Nema rezultata pretrage za laptop");

        results.openFirstProduct();

        ProductPage product = new ProductPage(driver, wait);
        product.addToCart();

        HeaderComponent header = new HeaderComponent(driver, wait);

        wait.until(d -> header.getBasketCount() > 0);

        Assert.assertTrue(header.getBasketCount() > 0, "Broj u košarici je 0 nakon dodavanja.");

        header.closeModalIfPresent();
        header.openCart();
        Assert.assertTrue(driver.getCurrentUrl().toLowerCase().contains("kosarica")
                        || driver.getCurrentUrl().toLowerCase().contains("cart"),
                "Nije otvorena stranica košarice. URL=" + driver.getCurrentUrl());
    }
}
