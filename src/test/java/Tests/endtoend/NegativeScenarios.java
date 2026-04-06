package Tests.endtoend;

import Listeners.IInvokedMethodListenerClass;
import Listeners.ITestResultListenerClass;
import Pages.P01_LoginPage;
import Pages.P02_HomePage;
import Pages.P03_CartPage;
import Pages.P04_CheckOutPage;
import Utilities.DataUtils;
import Utilities.LogsUtils;
import jdk.jfr.Description;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.io.IOException;
import java.time.Duration;

import static DriverFactory.DriverFactory.*;

@Listeners({IInvokedMethodListenerClass.class, ITestResultListenerClass.class})
public class NegativeScenarios {
    String browser = DataUtils.getPropertyValue("environments", "BROWSER");
    String loginUrl = DataUtils.getPropertyValue("environments", "LOGIN_URL");
    String userName = DataUtils.getJasonData("LoginData", "username");
    String password = DataUtils.getJasonData("LoginData", "password");
    String homeUrl = DataUtils.getPropertyValue("environments", "HOME_URL");
    String cartUrl = DataUtils.getPropertyValue("environments", "CART_URL");
    String overViewUrl = DataUtils.getPropertyValue("environments", "OVERVIEW_URL");
    String completePage = DataUtils.getPropertyValue("environments", "COMPLETE_URL");
    String firstName2 = DataUtils.getJasonData("checkoutinfo", "firstname2");
    String lastName2 = DataUtils.getJasonData("checkoutinfo", "lastname2");
    String postalCode2 = DataUtils.getJasonData("checkoutinfo", "postalcode2");
    String checkoutUrl = DataUtils.getPropertyValue("environments", "CHECKOUT_URL");
    SoftAssert softAssert = new SoftAssert();

    public NegativeScenarios() throws IOException {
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

    @Description("a scenario to log in , add random products to cart , try to make a check out when let information field blank and try to complete order")
    @Test
    public void completeOrderNegativeS1() {
        //log in
        new P01_LoginPage(getDriver()).enterUsername(userName)
                .enterPassword(password)
                .clickLogin();
        softAssert.assertEquals(getDriver().getCurrentUrl(), homeUrl);

        //add random products to cart and go to cart
        new P02_HomePage(getDriver()).addRandomProducts(3, 6)
                .clickOnCart();
        softAssert.assertEquals(getDriver().getCurrentUrl(), cartUrl);

        //got to checkout
        new P03_CartPage(getDriver()).clickOnCheckOut();
        softAssert.assertEquals(getDriver().getCurrentUrl(), checkoutUrl);

        //leave information field blank in checkout page and try to go to overview page
        new P04_CheckOutPage(getDriver()).fillInformationForm(firstName2, lastName2, postalCode2)
                .clickOnContinue();
        LogsUtils.info(firstName2 + " " + lastName2 + " " + postalCode2);
        softAssert.assertEquals(getDriver().getCurrentUrl(), overViewUrl);
        softAssert.assertTrue(new P04_CheckOutPage(getDriver()).isErrorVisible("Error: First Name is required"));

        //go to complete page and verifying order is completed
        //new P05_OverReviewPage(getDriver()).clickOnFinish();
        //softAssert.assertEquals(getDriver().getCurrentUrl(), completePage);

        //logout
        //new P02_HomePage(getDriver()).clickOnMenu().logOutChoice();
        //softAssert.assertEquals(getDriver().getCurrentUrl(), loginUrl);
        softAssert.assertAll();

    }

    @AfterMethod
    public void quit() {
        quitDriver();
    }
}

