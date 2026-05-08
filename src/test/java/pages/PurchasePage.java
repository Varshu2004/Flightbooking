package pages;
import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PurchasePage extends BasePage {

    public PurchasePage(WebDriver driver) {
        super(driver);
    }

    By name = By.id("inputName");
    By address = By.id("address");
    By city = By.id("city");
    By state = By.id("state");
    By zipCode = By.id("zipCode");
    By creditCardNumber = By.id("creditCardNumber");
    By creditCardMonth = By.id("creditCardMonth");
    By creditCardYear = By.id("creditCardYear");
    By nameOnCard = By.id("nameOnCard");
    By purchaseFlightBtn = By.cssSelector("input[type='submit']");


    public void enterPassengerDetails() {
        enterText(name, "Varshini");
        enterText(address, "Karur");
        enterText(city, "Karur");
        enterText(state, "Tamil Nadu");
        enterText(zipCode, "639001");
        enterText(creditCardNumber, "1234567890123456");
        enterText(creditCardMonth, "12");
        enterText(creditCardYear, "2028");
        enterText(nameOnCard, "Varshini");
    }

    public void clickPurchaseFlight() {
        clickElement(purchaseFlightBtn);
    }

    public boolean isNameFieldDisplayed() {
        return waitForElement(name).isDisplayed();
    }


}










}

