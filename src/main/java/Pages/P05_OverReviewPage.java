package Pages;

import Utilities.LogsUtils;
import Utilities.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class P05_OverReviewPage {
    private static WebDriver driver;
    private final By subTotal = By.className("summary_subtotal_label");
    private final By tax = By.className("summary_tax_label");
    private final By total = By.className("summary_total_label");
    private final By finishBtn = By.id("finish");


    public P05_OverReviewPage(WebDriver driver) {
        this.driver = driver;
    }

    public Float getSubTotal() {
        float subTotalNo = Float.parseFloat(Utility.getText(driver, subTotal).replace("Item total: $", ""));
        return subTotalNo;
    }

    public Float getTax() {
        float taxNo = Float.parseFloat(Utility.getText(driver, tax).replace("Tax: $", ""));
        return taxNo;
    }

    public Float getTotal() {
        String totalPrinted = Utility.getText(driver, total).replace("Total: $", "");
        LogsUtils.info("total appeared :" + totalPrinted);
        return Float.parseFloat(totalPrinted);
    }

    public String calculateTotalPrice() {
        LogsUtils.info("calculated total :" + (getSubTotal() + getTax()));
        return String.valueOf(getSubTotal() + getTax());
    }

    public Boolean comparingPrices() {

        return calculateTotalPrice().equals(String.valueOf(getTotal()));
    }

    public P06_FinishOrder clickOnFinish() {
        Utility.clickingOnElement(driver, finishBtn);
        return new P06_FinishOrder(driver);
    }

    public Boolean verifyCompletePage(String expectedResult) {
        try {
            Utility.generalWait(driver).until(ExpectedConditions.urlToBe(expectedResult));
        } catch (Exception e) {
            return false;
        }
        return true;
    }

}
