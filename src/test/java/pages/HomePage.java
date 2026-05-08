package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class HomePage extends BasePage {
    public HomePage(WebDriver driver) {
        super(driver);
    }

    By departure = By.name("fromPort");
    By destination = By.name("toPort");
    By findFlightsBtn = By.cssSelector("input[type='submit']");
    public void searchFlight(String from, String to) {

        Select fromDrop = new Select(waitForElement(departure));
        fromDrop.selectByVisibleText(from);
        Select toDrop = new Select(waitForElement(destination));
        toDrop.selectByVisibleText(to);
        clickElement(findFlightsBtn);
    }
}
