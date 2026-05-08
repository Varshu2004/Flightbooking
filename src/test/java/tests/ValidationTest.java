package tests;
import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.FlightListPage;
import pages.HomePage;
import pages.PurchasePage;


public class ValidationTest extends BaseTest {

    @Test
    public void verifyEmptyNameField() {
        HomePage homePage = new HomePage(driver);
        homePage.searchFlight("Boston", "London");
        FlightListPage listPage = new FlightListPage(driver);
        listPage.chooseFlight();
        PurchasePage purchasePage = new PurchasePage(driver);
        Assert.assertTrue(purchasePage.isNameFieldDisplayed());
    }


}