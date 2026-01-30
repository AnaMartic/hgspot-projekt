package hr.hgspot.tests;

import hr.hgspot.core.BaseTest;
import hr.hgspot.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SearchNavigationTest extends BaseTest {

    @Test
    public void search_shouldNavigateToResultsPage() {
        HomePage home = new HomePage(driver, wait);
        home.open();
        home.acceptCookiesIfPresent();
        home.typeInSearch("monitor");

        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.toLowerCase().contains("search")
                        || currentUrl.toLowerCase().contains("trazi")
                        || currentUrl.toLowerCase().contains("query")
                        || currentUrl.toLowerCase().contains("monitor"),
                "URL ne izgleda kao stranica rezultata pretrage. URL=" + currentUrl);
    }
}
