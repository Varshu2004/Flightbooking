package tests;
import base.BaseTest;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.FlightListPage;
import pages.HomePage;
import org.openqa.selenium.By;

public class RouteSearchTest extends BaseTest {

    @DataProvider(name = "routes")
    public Object[][] getData() {
        return new Object[][] {{"Boston","London"}, {"Paris","Rome"}, {"Philadelphia","Dublin"}};
    }
    @Test(dataProvider = "routes")
    public void verifyRoutes(String from, String to) {
        HomePage homePage = new HomePage(driver);
        homePage.searchFlight(from,to);
        FlightListPage listPage = new FlightListPage(driver);
        Assert.assertTrue(listPage.getFlightCount() > 0);
    }

    @Test(dataProvider = "routes")
    public void verifyFlightCountAndTitleTogether(String from, String to) {

        HomePage homePage = new HomePage(driver);
        FlightListPage listPage = new FlightListPage(driver);
        homePage.searchFlight(from, to);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//table/tbody/tr")));
        int count = listPage.getFlightCount();
        System.out.println("Flight count: " + count);
        Assert.assertTrue(count > 0, "No flights found for route: " + from + " to " + to);
        String actualTitle = driver.getTitle();
        System.out.println("Page title: " + actualTitle);
        Assert.assertTrue(actualTitle.contains("BlazeDemo") || actualTitle.toLowerCase().contains("reserve"),
                "Title mismatch for route: " + from + " to " + to);
    }
}