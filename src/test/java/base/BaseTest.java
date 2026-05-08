package base;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utilities.ConfigReader;
import utilities.Driverfactory;
import java.time.Duration;

public class BaseTest {
    public static WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = Driverfactory.getDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(
                Integer.parseInt(ConfigReader.getProperty("timeout"))));
        driver.get(ConfigReader.getProperty("baseUrl"));
    }

    @AfterMethod
    public void teardown() {
        driver.quit();
    }
}