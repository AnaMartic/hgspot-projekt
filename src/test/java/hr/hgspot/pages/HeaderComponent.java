package hr.hgspot.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.WebDriver;

public class HeaderComponent {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final By cartButton = By.id("desktop-cart-button");
    private final By basketNumber = By.id("basket-number-mobile");
    private final By modalOverlay = By.cssSelector("#modal.modal[style*='display: block'], #modal.modal");
    private final By modalClose = By.cssSelector("#modal .close, #modal [class*='close'], #modal button, #modal a");


    public HeaderComponent(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void openCart() {
        closeModalIfPresent();

        org.openqa.selenium.WebElement cart = wait.until(
                org.openqa.selenium.support.ui.ExpectedConditions.presenceOfElementLocated(cartButton)
        );

        try {
            wait.until(org.openqa.selenium.support.ui.ExpectedConditions.elementToBeClickable(cart)).click();
        } catch (org.openqa.selenium.ElementClickInterceptedException e) {
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", cart);
        }
    }

    public int getBasketCount() {
        String text = wait.until(ExpectedConditions.visibilityOfElementLocated(basketNumber)).getText();
        return Integer.parseInt(text.trim());
    }

    public void closeModalIfPresent() {
        try {
            if (!driver.findElements(modalOverlay).isEmpty()) {
                if (!driver.findElements(modalClose).isEmpty()) {
                    driver.findElements(modalClose).get(0).click();
                } else {
                    ((org.openqa.selenium.JavascriptExecutor) driver)
                            .executeScript("document.getElementById('modal').style.display='none';");
                }
            }
        } catch (Exception ignored) {}
    }
}
