package Pages;

import Utilities.LogsUtils;
import Utilities.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

public class P02_HomePage {
    private static List<WebElement> allProducts;
    private static List<WebElement> productsSelected;
    private static List<WebElement> productsToGetPrice;
    private static List<WebElement> priceElements;
    private static List<Float> actualPrices = new ArrayList<>();
    private final WebDriver driver;
    private final By addToCartButtonForAllProducts = By.xpath("//button[@class]");
    private final By numberProductsAdded = By.xpath("//button[.='Remove']");
    private final By numberOnCart = By.className("shopping_cart_badge");
    private final By cartIcon = By.className("shopping_cart_link");
    private final By menu = By.id("react-burger-menu-btn");
    private final By logOut = By.id("logout_sidebar_link");
    private final By selectedElementsWithPrice = By.xpath("//button[.=\"Remove\"]//preceding-sibling::div[@class='inventory_item_price']");
    private final By filter = By.className("product_sort_container");
    private final By prices = By.className("inventory_item_price");
    private final By item1 = By.id("add-to-cart-sauce-labs-backpack");
    private final By item2 = By.id("add-to-cart-sauce-labs-bike-light");
    private final By item3 = By.id("add-to-cart-sauce-labs-bolt-t-shirt");
    private float totalPrice = 0;

    public P02_HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public P02_HomePage clickOnAllItems() {
        allProducts = driver.findElements(addToCartButtonForAllProducts);
        LogsUtils.info("number of products add to card" + allProducts.size());
        for (int i = 1; i <= allProducts.size(); i++) {
            By addToCartButtonForAllProducts = By.xpath("(//button[@class])[" + i + "]");
            Utility.clickingOnElement(driver, addToCartButtonForAllProducts);
        }
        return this;
    }

    public String getNumberOnCart() {
        try {
            LogsUtils.info("number of products on cart" + Utility.getText(driver, numberOnCart));
            System.out.println(Utility.getText(driver, numberOnCart) + "cart icon");
            return Utility.getText(driver, numberOnCart);
        } catch (Exception e) {
            LogsUtils.error(e.getMessage());
            return "0";
        }
    }

    public String numberProductsAddedAlready() {
        try {
            productsSelected = driver.findElements(numberProductsAdded);
            System.out.println(productsSelected.size() + "items clicked on");
            LogsUtils.info("number of products already selected" + productsSelected.size());
            return String.valueOf(productsSelected.size());
        } catch (Exception e) {
            LogsUtils.error(e.getMessage());
            return "0";
        }
    }

    public P02_HomePage addRandomProducts(int numberOfProductsNeeded, int totalNumberOfProducts) {
        Set<Integer> randomNumbers = Utility.generateUniqueNumbers(numberOfProductsNeeded, totalNumberOfProducts);
        for (int random : randomNumbers) {
            By addToCartButtonForAllProducts = By.xpath("(//button[@class])[" + random + "]");
            Utility.clickingOnElement(driver, addToCartButtonForAllProducts);
        }
        return this;
    }

    public Boolean comparingAllProductsToCartNumber() {
        return getNumberOnCart().equals(numberProductsAddedAlready());
    }

    public P03_CartPage clickOnCart() {
        Utility.clickingOnElement(driver, cartIcon);
        return new P03_CartPage(driver);
    }


    public Boolean verifyFilter() {
        priceElements = driver.findElements(prices);
        for (WebElement e : priceElements) {
            String pricesNo = e.getText().replace("$", "");
            actualPrices.add(Float.parseFloat(pricesNo));
        }
        List<Float> expectedPrices = new ArrayList<>(actualPrices);
        Collections.sort(expectedPrices);
        return expectedPrices.equals(actualPrices);

    }

    public P02_HomePage chooseFromFilter() {
        Utility.selectingFromDropDown(driver, filter, "Price (low to high)");
        return this;
    }


    public Boolean movedToCartPage(String expectedResult) {
        try {
            return driver.getCurrentUrl().equals(expectedResult);
        } catch (Exception e) {
            return false;
        }
    }

    public P02_HomePage clickOnMenu() {
        Utility.clickingOnElement(driver, menu);
        return this;
    }

    public P01_LoginPage logOutChoice() {
        Utility.generalWait(driver);
        Utility.clickingOnElement(driver, logOut);
        return new P01_LoginPage(driver);
    }

    public Boolean verifyLogout(String expectedResult) {
        try {
            //Utility.generalWait(driver).until(ExpectedConditions.urlToBe(expectedResult));
            System.out.println("in true " + driver.getCurrentUrl());
            return driver.getCurrentUrl().equals(expectedResult);

        } catch (Exception e) {
            System.out.println("in false" + driver.getCurrentUrl());
            return false;
        }
    }

    public String totalPriceOfSelectedItems() {
        try {
            productsToGetPrice = driver.findElements(selectedElementsWithPrice);
            for (int i = 1; i <= productsToGetPrice.size(); i++) {
                By elements = By.xpath("(//button[.=\"Remove\"]//preceding-sibling::div[@class='inventory_item_price'])[" + i + "]");
                String priceText = Utility.getText(driver, elements);
                totalPrice += Float.parseFloat(priceText.replace("$", ""));
                LogsUtils.info("prices selected on land page" + totalPrice);
            }
            return String.valueOf(totalPrice);
        } catch (Exception e) {
            LogsUtils.info(e.getMessage());
            return "0";
        }
    }

    public P02_HomePage addToCartSpecific(String itemName) {
        Utility.clickingOnElement(driver, By.id("add-to-cart-sauce-labs-" + itemName));
        return this;
    }


}
