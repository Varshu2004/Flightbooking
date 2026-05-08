package tests;
import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

public class FlightPurchaseTest extends BaseTest {

    @Test
    public void verifyPurchaseFlow() {
        HomePage homePage = new HomePage(driver);
        homePage.searchFlight("Boston", "London");
        FlightListPage listPage = new FlightListPage(driver);
        listPage.chooseFlight();
        PurchasePage purchasePage = new PurchasePage(driver);
        purchasePage.enterPassengerDetails();
        purchasePage.clickPurchaseFlight();
        ConfirmationPage confirm = new ConfirmationPage(driver);
        Assert.assertTrue(confirm.getBookingId().length() > 0);
    }
}
