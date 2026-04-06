package Tests;

import Listeners.IInvokedMethodListenerClass;
import Listeners.ITestResultListenerClass;
import Pages.P01_LoginPage;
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
public class TC01_LoginTest {
    String browser = DataUtils.getPropertyValue("environments", "BROWSER");
    String loginUrl = DataUtils.getPropertyValue("environments", "LOGIN_URL");
    String userName = DataUtils.getJasonData("LoginData", "username");
    String password = DataUtils.getJasonData("LoginData", "password");
    String homeUrl = DataUtils.getPropertyValue("environments", "HOME_URL");
    String userName2 = DataUtils.getJasonData("LoginData", "username2");
    String password2 = DataUtils.getJasonData("LoginData", "password2");
    String userName3 = DataUtils.getJasonData("LoginData", "username3");
    String password3 = DataUtils.getJasonData("LoginData", "password3");

    public TC01_LoginTest() throws IOException {
    }

    @BeforeMethod
    public void setUp() {
        setupDriver(browser);
        LogsUtils.info("browser chrome is opened");
        getDriver().get(loginUrl);
        LogsUtils.info("Swag labs website is opened");
        getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

    }

    @Test
    public void validLoginTC() {
        new P01_LoginPage(getDriver()).enterUsername(userName)
                .enterPassword(password)
                .clickLogin();
        Assert.assertTrue(new P01_LoginPage(getDriver()).assertLoginTC(homeUrl));
    }

    @Test
    public void blankLoginTC() {
        new P01_LoginPage(getDriver()).enterUsername(userName2)
                .enterPassword(password2)
                .clickLogin();
        Assert.assertTrue(new P01_LoginPage(getDriver()).assertLoginTC(homeUrl));
    }

    @Test
    public void invalidLoginTC() {
        new P01_LoginPage(getDriver()).enterUsername(userName3)
                .enterPassword(password3)
                .clickLogin();
        Assert.assertTrue(new P01_LoginPage(getDriver()).assertLoginTC(homeUrl));
    }


    @AfterMethod
    public void quit() {
        quitDriver();
    }
}
