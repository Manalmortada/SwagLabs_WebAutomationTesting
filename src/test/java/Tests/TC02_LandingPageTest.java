package Tests;

import Listeners.IInvokedMethodListenerClass;
import Listeners.ITestResultListenerClass;
import Pages.P01_LoginPage;
import Pages.P02_HomePage;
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
public class TC02_LandingPageTest {
    String browser = DataUtils.getPropertyValue("environments", "BROWSER");
    String loginUrl = DataUtils.getPropertyValue("environments", "LOGIN_URL");
    String userName = DataUtils.getJasonData("LoginData", "username");
    String password = DataUtils.getJasonData("LoginData", "password");
    String homeUrl = DataUtils.getPropertyValue("environments", "HOME_URL");
    String cartUrl = DataUtils.getPropertyValue("environments", "CART_URL");

    public TC02_LandingPageTest() throws IOException {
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
    public void addingAllProductsToCartTC() {
        new P01_LoginPage(getDriver()).enterUsername(userName)
                .enterPassword(password)
                .clickLogin()
                .clickOnAllItems();
        ;
        Assert.assertTrue(new P02_HomePage(getDriver()).comparingAllProductsToCartNumber());
    }

    @Test
    public void addingRandomProductsToCartTC() {
        new P01_LoginPage(getDriver()).enterUsername(userName)
                .enterPassword(password)
                .clickLogin()
                .addRandomProducts(3, 6);

        Assert.assertTrue(new P02_HomePage(getDriver()).comparingAllProductsToCartNumber());
    }

    @Test
    public void verifyCartPage() {
        new P01_LoginPage(getDriver()).enterUsername(userName)
                .enterPassword(password)
                .clickLogin()
                .clickOnCart();

        Assert.assertTrue(new P02_HomePage(getDriver()).movedToCartPage(cartUrl));
    }

    @Test
    public void verifyLogOutTC() {
        new P01_LoginPage(getDriver()).enterUsername(userName)
                .enterPassword(password)
                .clickLogin()
                .clickOnMenu().logOutChoice();

        Assert.assertEquals(getDriver().getCurrentUrl(), loginUrl);
    }

    @Test
    public void verifyFilterTC() {
        new P01_LoginPage(getDriver()).enterUsername(userName)
                .enterPassword(password)
                .clickLogin()
                .chooseFromFilter();

        Assert.assertTrue(new P02_HomePage(getDriver()).verifyFilter());
    }


    @AfterMethod
    public void quit() {
        quitDriver();
    }

}
