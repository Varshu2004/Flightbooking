package tests;
import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.FlightListPage;
import pages.HomePage;

public class FlightSearchTest extends BaseTest {

    @Test
    public void verifyFlightSearch() {
        HomePage homePage = new HomePage(driver);
        homePage.searchFlight("Boston", "London");
        FlightListPage listPage = new FlightListPage(driver);
        Assert.assertTrue(listPage.getFlightCount() > 0);
    }
    @Test
    public void verifyFlightResultDetails() {
        HomePage homePage = new HomePage(driver);
        homePage.searchFlight("Boston", "London");
        FlightListPage listPage = new FlightListPage(driver);
        Assert.assertTrue(listPage.verifyFlightDetailsPresent());
    }
}
