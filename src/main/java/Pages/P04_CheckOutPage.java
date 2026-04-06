package Pages;

import Utilities.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class P04_CheckOutPage {
    private static WebDriver driver;
    private final By firstNameField = By.id("first-name");
    private final By lastNameField = By.id("last-name");
    private final By postalCodeField = By.id("postal-code");
    private final By continuebtn = By.id("continue");
    private final By cancelBtn = By.id("cancel");
    By errorMessage = By.cssSelector("h3[data-test='error']");

    public P04_CheckOutPage(WebDriver driver) {
        this.driver = driver;
    }

    public P04_CheckOutPage fillInformationForm(String firstName, String lastName, String postalCode) {
        Utility.sendData(driver, firstNameField, firstName);
        Utility.sendData(driver, lastNameField, lastName);
        Utility.sendData(driver, postalCodeField, postalCode);
        return this;
    }

    public P05_OverReviewPage clickOnContinue() {
        Utility.clickingOnElement(driver, continuebtn);
        return new P05_OverReviewPage(driver);
    }

    public P03_CartPage clickOnCancel() {
        Utility.clickingOnElement(driver, cancelBtn);
        return new P03_CartPage(driver);
    }


    public Boolean verifyOverReviewPage(String expectedResult) {
        try {
            Utility.generalWait(driver).until(ExpectedConditions.urlToBe(expectedResult));
        } catch (Exception e) {
            return false;
        }
        return true;
    }

    public boolean isErrorVisible(String expectedMessage) {
        try {
            WebElement error = new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.visibilityOfElementLocated(errorMessage));
            return error.getText().trim().equals(expectedMessage);
        } catch (Exception e) {
            return false;
        }
    }


}
