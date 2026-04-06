package Tests;

import Listeners.IInvokedMethodListenerClass;
import Listeners.ITestResultListenerClass;
import Pages.P01_LoginPage;
import Pages.P05_OverReviewPage;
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
public class TC05_OverViewTest {
    String browser = DataUtils.getPropertyValue("environments", "BROWSER");
    String loginUrl = DataUtils.getPropertyValue("environments", "LOGIN_URL");
    String userName = DataUtils.getJasonData("LoginData", "username");
    String password = DataUtils.getJasonData("LoginData", "password");
    String checkoutUrl = DataUtils.getPropertyValue("environments", "CHECKOUT_URL");
    String completePage = DataUtils.getPropertyValue("environments", "COMPLETE_URL");
    String firstName = DataUtils.getJasonData("checkoutinfo", "firstname");
    String lastName = DataUtils.getJasonData("checkoutinfo", "lastname");
    String postalCode = DataUtils.getJasonData("checkoutinfo", "postalcode");


    public TC05_OverViewTest() throws IOException {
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
    public void comparingPricesTest() {
        new P01_LoginPage(getDriver()).enterUsername(userName)
                .enterPassword(password)
                .clickLogin()
                .clickOnAllItems()
                .clickOnCart()
                .clickOnCheckOut()
                .fillInformationForm(firstName, lastName, postalCode)
                .clickOnContinue();
        LogsUtils.info(firstName + " " + lastName + " " + postalCode);
        Assert.assertTrue(new P05_OverReviewPage(getDriver()).comparingPrices());

    }

    @Test
    public void verifyGoToCompletePage() {
        new P01_LoginPage(getDriver()).enterUsername(userName)
                .enterPassword(password)
                .clickLogin()
                .addRandomProducts(3, 6)
                .clickOnCart()
                .clickOnCheckOut()
                .fillInformationForm(firstName, lastName, postalCode)
                .clickOnContinue()
                .clickOnFinish();
        LogsUtils.info(firstName + " " + lastName + " " + postalCode);
        Assert.assertTrue(new P05_OverReviewPage(getDriver()).verifyCompletePage(completePage));

    }


    @AfterMethod
    public void quit() {
        quitDriver();
    }
}
