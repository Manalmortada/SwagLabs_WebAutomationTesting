package Pages;

import Utilities.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class P06_FinishOrder {
    private static WebDriver driver;
    private final By thanksMessage = By.tagName("h2");
    private final By homeBtn = By.id("back-to-products");

    public P06_FinishOrder(WebDriver driver) {

        this.driver = driver;
    }

    public Boolean checkVisibility() {
        return Utility.finWebElement(driver, thanksMessage).isDisplayed();
    }

    public P02_HomePage clickOnHomeBtn() {
        Utility.clickingOnElement(driver, homeBtn);
        return new P02_HomePage(driver);
    }

    public Boolean verifyHomePage(String expectedResult) {
        try {
            Utility.generalWait(driver).until(ExpectedConditions.urlToBe(expectedResult));
        } catch (Exception e) {
            return false;
        }
        return true;
    }
}
