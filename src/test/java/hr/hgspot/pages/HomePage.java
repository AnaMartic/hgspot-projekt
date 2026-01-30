package hr.hgspot.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private static final String URL = "https://www.hgspot.hr/";
    private final By searchInput = By.cssSelector("input[type='search'], input[name='search'], input[name='q']");

    private final By cookieAcceptButton = By.cssSelector(
            "button[id*='accept'], button[class*='accept'], button[aria-label*='accept']," +
                    "button[id*='cookie'], button[class*='cookie']"
    );

    public HomePage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void open() {
        driver.get(URL);
    }

    public boolean isLoaded() {
        return driver.getTitle() != null && !driver.getTitle().trim().isEmpty();
    }

    public void acceptCookiesIfPresent() {
        try {
            WebElement btn = wait.until(ExpectedConditions.presenceOfElementLocated(cookieAcceptButton));
            if (btn.isDisplayed() && btn.isEnabled()) btn.click();
        } catch (Exception ignored) {
        }
    }

    public void typeInSearch(String query) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(searchInput));
        input.clear();
        input.sendKeys(query);
        input.submit();
    }
}
