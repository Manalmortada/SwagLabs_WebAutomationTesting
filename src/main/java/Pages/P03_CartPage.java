package Pages;

import Utilities.LogsUtils;
import Utilities.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class P03_CartPage {
    private static List<WebElement> productsToGetPrice;
    private final WebDriver driver;
    private final By selectedElementsWithPrice = By.xpath("//button[.=\"Remove\"]//preceding-sibling::div[@class='inventory_item_price']");
    private final By checkOutBtn = By.id("checkout");
    private final By continueShopping = By.id("continue-shopping");
    private final By removeBtn = By.xpath("//button[.='Remove']");
    private float totalPrice = 0;


    public P03_CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public String totalPriceOfCartItems() {
        try {
            productsToGetPrice = driver.findElements(selectedElementsWithPrice);
            for (int i = 1; i <= productsToGetPrice.size(); i++) {
                By elements = By.xpath("(//button[.=\"Remove\"]//preceding-sibling::div[@class='inventory_item_price'])[" + i + "]");
                String priceText = Utility.getText(driver, elements);
                totalPrice += Float.parseFloat(priceText.replace("$", ""));
                LogsUtils.info("prices selected on cart page" + totalPrice);
            }
            return String.valueOf(totalPrice);
        } catch (Exception e) {
            LogsUtils.info(e.getMessage());
            return "0";
        }
    }

    public Boolean comparingPrices(String prices) {
        return totalPriceOfCartItems().equals(prices);
    }

    public P02_HomePage clickOnContinueShop() {
        Utility.clickingOnElement(driver, continueShopping);
        return new P02_HomePage(driver);
    }

    public Boolean verifyContinueShop(String expectedResult) {
        try {
            Utility.generalWait(driver).until(ExpectedConditions.urlToBe(expectedResult));
        } catch (Exception e) {
            return false;
        }
        return true;
    }

    public P04_CheckOutPage clickOnCheckOut() {
        Utility.clickingOnElement(driver, checkOutBtn);
        return new P04_CheckOutPage(driver);
    }

    public Boolean checkoutPage(String expectedResult) {
        try {
            return driver.getCurrentUrl().equals(expectedResult);
        } catch (Exception e) {
            return false;
        }
    }

    public P03_CartPage removeFromCartSpecific(String itemName) {
        Utility.clickingOnElement(driver, By.id("remove-sauce-labs-" + itemName));
        return this;
    }


}
