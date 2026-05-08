package tests;
import base.BaseTest;
import org.testng.annotations.Test;
import pages.HomePage;

public class FlightSelectionTest extends BaseTest {

    @Test
    public void verifyFlightSelection() {
        HomePage homePage = new HomePage(driver);
        homePage.searchFlight("Boston", "London");

    }
}

