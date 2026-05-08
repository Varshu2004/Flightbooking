package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.List;

public class FlightListPage extends BasePage {

    public FlightListPage(WebDriver driver) {

        super(driver);
    }

    By rows = By.xpath("//table/tbody/tr");

    By chooseFlightBtn =
            By.xpath("(//input[@value='Choose This Flight'])[1]");

    By price = By.xpath("//table/tbody/tr[1]/td[6]");
    public int getFlightCount() {

        List list = driver.findElements(rows);

        return list.size();
    }

    public String getPrice() {

        return waitForElement(price).getText();
    }

    public void chooseFlight() {

        clickElement(chooseFlightBtn);
    }
    By tableRows =
            By.xpath("//table/tbody/tr");

    public int getRowCount() {

        return driver.findElements(tableRows)
                .size();
    }

    public boolean verifyFlightDetailsPresent() {

        int rows =
                driver.findElements(tableRows).size();

        for(int i = 1; i <= rows; i++) {

            String flightNumber =
                    driver.findElement(
                                    By.xpath(
                                            "//table/tbody/tr[" + i + "]/td[2]"))
                            .getText();

            String airline =
                    driver.findElement(
                                    By.xpath(
                                            "//table/tbody/tr[" + i + "]/td[3]"))
                            .getText();

            String departure =
                    driver.findElement(
                                    By.xpath(
                                            "//table/tbody/tr[" + i + "]/td[4]"))
                            .getText();

            String arrival =
                    driver.findElement(
                                    By.xpath(
                                            "//table/tbody/tr[" + i + "]/td[5]"))
                            .getText();

            if(flightNumber.isEmpty()
                    || airline.isEmpty()
                    || departure.isEmpty()
                    || arrival.isEmpty()) {

                return false;
            }
        }

        return true;
    }
}