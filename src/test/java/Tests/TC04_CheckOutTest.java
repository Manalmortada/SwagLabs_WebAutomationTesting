package Tests;

import Listeners.IInvokedMethodListenerClass;
import Listeners.ITestResultListenerClass;
import Pages.P01_LoginPage;
import Pages.P04_CheckOutPage;
import Utilities.DataUtils;
import Utilities.LogsUtils;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import java.io.IOException;
import java.time.Duration;

import static DriverFactory.DriverFactory.*;

@Listeners({IInvokedMethodListenerClass.class, ITestResultListenerClass.class})
public class TC04_CheckOutTest {
    String browser = DataUtils.getPropertyValue("environments", "BROWSER");
    String loginUrl = DataUtils.getPropertyValue("environments", "LOGIN_URL");
    String userName = DataUtils.getJasonData("LoginData", "username");
    String password = DataUtils.getJasonData("LoginData", "password");
    String homeUrl = DataUtils.getPropertyValue("environments", "HOME_URL");
    String checkoutUrl = DataUtils.getPropertyValue("environments", "CHECKOUT_URL");
    String cartUrl = DataUtils.getPropertyValue("environments", "CART_URL");
    String overViewUrl = DataUtils.getPropertyValue("environments", "OVERVIEW_URL");
    String firstName = DataUtils.getJasonData("checkoutinfo", "firstname");
    String lastName = DataUtils.getJasonData("checkoutinfo", "lastname");
    String postalCode = DataUtils.getJasonData("checkoutinfo", "postalcode");
    String firstName2 = DataUtils.getJasonData("checkoutinfo", "firstname2");
    String lastName2 = DataUtils.getJasonData("checkoutinfo", "lastname2");
    String postalCode2 = DataUtils.getJasonData("checkoutinfo", "postalcode2");

    public TC04_CheckOutTest() throws IOException {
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
    public void checkOutSteps() {
        new P01_LoginPage(getDriver()).enterUsername(userName)
                .enterPassword(password)
                .clickLogin()
                .addRandomProducts(3, 6)
                .clickOnCart()
                .clickOnCheckOut()
                .fillInformationForm(firstName, lastName, postalCode)
                .clickOnContinue();
        LogsUtils.info(firstName + " " + lastName + " " + postalCode);
        Assert.assertTrue(new P04_CheckOutPage(getDriver()).verifyOverReviewPage(overViewUrl));

    }

    @Test
    public void checkOutBlankSteps() {
        new P01_LoginPage(getDriver()).enterUsername(userName)
                .enterPassword(password)
                .clickLogin()
                .addRandomProducts(3, 6)
                .clickOnCart()
                .clickOnCheckOut()
                .fillInformationForm(firstName2, lastName2, postalCode2)
                .clickOnContinue();
        LogsUtils.info("blank");

        Assert.assertTrue(new P04_CheckOutPage(getDriver()).verifyOverReviewPage(overViewUrl));

    }

    @Test
    public void verifyCancelBtn() {
        new P01_LoginPage(getDriver()).enterUsername(userName)
                .enterPassword(password)
                .clickLogin()
                .addRandomProducts(3, 6)
                .clickOnCart()
                .clickOnCheckOut()
                .clickOnCancel();
        LogsUtils.info("blank");

        Assert.assertEquals(getDriver().getCurrentUrl(), cartUrl);

    }

    @AfterMethod
    public void quit() {
        quitDriver();
    }
}
