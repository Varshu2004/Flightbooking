package pages;
import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class ConfirmationPage extends BasePage {
    public ConfirmationPage(WebDriver driver) {

        super(driver);
    }

    By bookingId = By.xpath("//table/tbody/tr[1]/td[2]");
    By thankYouMsg = By.tagName("h1");

    public String getBookingId() {
        return waitForElement(bookingId).getText();
    }

    public String getThankYouMessage() {
        return waitForElement(thankYouMsg).getText();
    }
}
