package hr.hgspot.tests;

import hr.hgspot.core.BaseTest;
import hr.hgspot.pages.HomePage;
import hr.hgspot.pages.SearchResultsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SearchTest extends BaseTest {

    @Test
    public void search_shouldReturnResults() {
        HomePage home = new HomePage(driver, wait);
        home.open();
        home.acceptCookiesIfPresent();
        home.typeInSearch("laptop");

        SearchResultsPage results = new SearchResultsPage(driver, wait);
        Assert.assertTrue(results.hasResults(), "Nema rezultata pretrage");
    }
}
