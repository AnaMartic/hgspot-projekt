package hr.hgspot.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By cartItem = By.cssSelector("[class*='cart-item'], [data-cart-item], [class*='basket'] [class*='item']");

    public CartPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public boolean hasAnyItemQuickCheck() {
        return driver.findElements(cartItem).size() > 0;
    }
}
