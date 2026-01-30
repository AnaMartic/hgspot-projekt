package hr.hgspot.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;

public class SearchResultsPage {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final By productCard = By.cssSelector("[class*='product'], [class*='Product']");
    private final By productLinkInCard = By.cssSelector("a[href*='/'], a[href*='product'], a[href*='proizvod']");

    public SearchResultsPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public boolean hasResults() {
        try {
            return !wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(productCard)).isEmpty();
        } catch (Exception e) {
            return false;
        }
    }

    public void openFirstProduct() {
        List<WebElement> cards = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(productCard));
        WebElement first = cards.get(0);

        List<WebElement> links = first.findElements(productLinkInCard);
        if (!links.isEmpty()) {
            wait.until(ExpectedConditions.elementToBeClickable(links.get(0))).click();
        } else {
            wait.until(ExpectedConditions.elementToBeClickable(first)).click();
        }
    }
}
