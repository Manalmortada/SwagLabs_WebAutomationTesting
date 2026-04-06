package Tests.endtoend;

import Listeners.IInvokedMethodListenerClass;
import Listeners.ITestResultListenerClass;
import Pages.*;
import Utilities.DataUtils;
import Utilities.LogsUtils;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.io.IOException;
import java.time.Duration;

import static DriverFactory.DriverFactory.*;

@Listeners({IInvokedMethodListenerClass.class, ITestResultListenerClass.class})
public class PositiveScenarios {
    String browser = DataUtils.getPropertyValue("environments", "BROWSER");
    String loginUrl = DataUtils.getPropertyValue("environments", "LOGIN_URL");
    String userName = DataUtils.getJasonData("LoginData", "username");
    String password = DataUtils.getJasonData("LoginData", "password");
    String homeUrl = DataUtils.getPropertyValue("environments", "HOME_URL");
    String cartUrl = DataUtils.getPropertyValue("environments", "CART_URL");
    String overViewUrl = DataUtils.getPropertyValue("environments", "OVERVIEW_URL");
    String completePage = DataUtils.getPropertyValue("environments", "COMPLETE_URL");
    String firstName = DataUtils.getJasonData("checkoutinfo", "firstname");
    String lastName = DataUtils.getJasonData("checkoutinfo", "lastname");
    String postalCode = DataUtils.getJasonData("checkoutinfo", "postalcode");
    String item1 = DataUtils.getJasonData("ProductsName", "item1");
    String item2 = DataUtils.getJasonData("ProductsName", "item2");
    String item3 = DataUtils.getJasonData("ProductsName", "item3");
    String checkoutUrl = DataUtils.getPropertyValue("environments", "CHECKOUT_URL");
    SoftAssert softAssert = new SoftAssert();

    public PositiveScenarios() throws IOException {
    }

    @BeforeMethod
    public void setUp() {
        setupDriver(browser);
        LogsUtils.info("browser chrome is opened");
        getDriver().get(loginUrl);
        LogsUtils.info("Swag labs website is opened");
        getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        getDriver().manage().window().maximize();
    }

    @Test
    public void completeOrderS1() {
        //log in
        new P01_LoginPage(getDriver()).enterUsername(userName)
                .enterPassword(password)
                .clickLogin();
        softAssert.assertTrue(new P01_LoginPage(getDriver()).assertLoginTC(homeUrl));

        //add random products to cart and go to cart
        new P02_HomePage(getDriver()).addRandomProducts(3, 6)
                .clickOnCart();
        softAssert.assertTrue(new P02_HomePage(getDriver()).movedToCartPage(cartUrl));

        //got to checkout
        new P03_CartPage(getDriver()).clickOnCheckOut();
        softAssert.assertTrue(new P03_CartPage(getDriver()).checkoutPage(checkoutUrl));

        //fill information in checkout page and go to overview page
        new P04_CheckOutPage(getDriver()).fillInformationForm(firstName, lastName, postalCode)
                .clickOnContinue();
        LogsUtils.info(firstName + " " + lastName + " " + postalCode);
        softAssert.assertTrue(new P04_CheckOutPage(getDriver()).verifyOverReviewPage(overViewUrl));

        //go to complete page and verifying order is completed
        new P05_OverReviewPage(getDriver()).clickOnFinish();
        softAssert.assertTrue(new P05_OverReviewPage(getDriver()).verifyCompletePage(completePage));

        //logout
        new P02_HomePage(getDriver()).clickOnMenu().logOutChoice();
        softAssert.assertEquals(getDriver().getCurrentUrl(), loginUrl);
        softAssert.assertAll();

    }

    @Test
    public void completeOrderWithEditS2() {
        //log in
        new P01_LoginPage(getDriver()).enterUsername(userName)
                .enterPassword(password)
                .clickLogin();
        softAssert.assertTrue(new P01_LoginPage(getDriver()).assertLoginTC(homeUrl));

        //add random products to cart and go to cart
        new P02_HomePage(getDriver()).addToCartSpecific(item1).addToCartSpecific(item2)
                .clickOnCart();
        softAssert.assertTrue(new P02_HomePage(getDriver()).movedToCartPage(cartUrl));

        //got to checkout
        new P03_CartPage(getDriver()).removeFromCartSpecific(item1).clickOnContinueShop().addToCartSpecific(item3).clickOnCart()
                .clickOnCheckOut();
        softAssert.assertTrue(new P03_CartPage(getDriver()).checkoutPage(checkoutUrl));

        //fill information in checkout page and go to overview page
        new P04_CheckOutPage(getDriver()).fillInformationForm(firstName, lastName, postalCode)
                .clickOnContinue();
        LogsUtils.info(firstName + " " + lastName + " " + postalCode);
        softAssert.assertTrue(new P04_CheckOutPage(getDriver()).verifyOverReviewPage(overViewUrl));

        //go to complete page and verifying order is completed
        new P05_OverReviewPage(getDriver()).clickOnFinish();
        softAssert.assertTrue(new P05_OverReviewPage(getDriver()).verifyCompletePage(completePage));

        //logout
        new P02_HomePage(getDriver()).clickOnMenu().logOutChoice();
        softAssert.assertEquals(getDriver().getCurrentUrl(), loginUrl);
        softAssert.assertAll();

    }

    @Test
    public void completeOrderS3() {
        //log in
        new P01_LoginPage(getDriver()).enterUsername(userName)
                .enterPassword(password)
                .clickLogin();
        softAssert.assertTrue(new P01_LoginPage(getDriver()).assertLoginTC(homeUrl));

        //add random products to cart and go to cart
        new P02_HomePage(getDriver()).addRandomProducts(3, 6)
                .clickOnCart();
        softAssert.assertTrue(new P02_HomePage(getDriver()).movedToCartPage(cartUrl));

        //got to checkout
        new P03_CartPage(getDriver()).clickOnCheckOut();
        softAssert.assertTrue(new P03_CartPage(getDriver()).checkoutPage(checkoutUrl));

        //fill information in checkout page and go to overview page
        new P04_CheckOutPage(getDriver()).fillInformationForm(firstName, lastName, postalCode)
                .clickOnContinue();
        LogsUtils.info(firstName + " " + lastName + " " + postalCode);
        softAssert.assertTrue(new P04_CheckOutPage(getDriver()).verifyOverReviewPage(overViewUrl));

        new P02_HomePage(getDriver()).clickOnMenu().logOutChoice();
        softAssert.assertEquals(getDriver().getCurrentUrl(), loginUrl);

        new P01_LoginPage(getDriver()).enterUsername(userName)
                .enterPassword(password)
                .clickLogin();
        softAssert.assertTrue(new P01_LoginPage(getDriver()).assertLoginTC(homeUrl));

        new P02_HomePage(getDriver()).clickOnCart();
        softAssert.assertTrue(new P02_HomePage(getDriver()).movedToCartPage(cartUrl));

        //got to checkout
        new P03_CartPage(getDriver()).clickOnCheckOut();
        softAssert.assertTrue(new P03_CartPage(getDriver()).checkoutPage(checkoutUrl));

        //fill information in checkout page and go to overview page
        new P04_CheckOutPage(getDriver()).fillInformationForm(firstName, lastName, postalCode)
                .clickOnContinue();
        LogsUtils.info(firstName + " " + lastName + " " + postalCode);
        softAssert.assertTrue(new P04_CheckOutPage(getDriver()).verifyOverReviewPage(overViewUrl));

        //go to complete page and verifying order is completed
        new P05_OverReviewPage(getDriver()).clickOnFinish();
        softAssert.assertTrue(new P05_OverReviewPage(getDriver()).verifyCompletePage(completePage));

        //logout
        new P02_HomePage(getDriver()).clickOnMenu().logOutChoice();
        softAssert.assertEquals(getDriver().getCurrentUrl(), loginUrl);
        softAssert.assertAll();

    }


    @AfterMethod
    public void quit() {
        quitDriver();
    }
}
