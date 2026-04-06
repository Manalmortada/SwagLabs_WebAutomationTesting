package Tests;

import Listeners.IInvokedMethodListenerClass;
import Listeners.ITestResultListenerClass;
import Pages.P01_LoginPage;
import Pages.P02_HomePage;
import Pages.P03_CartPage;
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
public class TC03_CartTest {
    String browser = DataUtils.getPropertyValue("environments", "BROWSER");
    String loginUrl = DataUtils.getPropertyValue("environments", "LOGIN_URL");
    String userName = DataUtils.getJasonData("LoginData", "username");
    String password = DataUtils.getJasonData("LoginData", "password");
    String homeUrl = DataUtils.getPropertyValue("environments", "HOME_URL");
    String checkoutUrl = DataUtils.getPropertyValue("environments", "CHECKOUT_URL");

    public TC03_CartTest() throws IOException {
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
    public void comparePrices() {
        String totalPrices = new P01_LoginPage(getDriver()).enterUsername(userName)
                .enterPassword(password)
                .clickLogin()
                .addRandomProducts(2, 6)
                .totalPriceOfSelectedItems();

        new P02_HomePage(getDriver()).clickOnCart();

        Assert.assertTrue(new P03_CartPage(getDriver()).comparingPrices(totalPrices));
    }

    @Test
    public void continueShopping() {
        new P01_LoginPage(getDriver()).enterUsername(userName)
                .enterPassword(password)
                .clickLogin()
                .addRandomProducts(3, 6)
                .clickOnCart()
                .clickOnContinueShop();

        Assert.assertTrue(new P03_CartPage(getDriver()).verifyContinueShop(homeUrl));

    }

    @Test
    public void toCheckPagePage() {
        new P01_LoginPage(getDriver()).enterUsername(userName)
                .enterPassword(password)
                .clickLogin()
                .addRandomProducts(3, 6)
                .clickOnCart()
                .clickOnCheckOut();

        Assert.assertTrue(new P03_CartPage(getDriver()).checkoutPage(checkoutUrl));

    }


    @AfterMethod
    public void quit() {
        quitDriver();
    }

}
