package listeners;
import com.aventstack.extentreports.*;
import org.testng.*;
import utilities.ExtendManager;
import utilities.ScreenshotUtil;
import base.BaseTest;

public class TestListener implements ITestListener {
    ExtentReports extent = ExtendManager.getInstance();
    ExtentTest test;

    @Override
    public void onTestStart(ITestResult result) {
        test = extent.createTest(result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.pass("Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        test.fail(result.getThrowable());
        String path = ScreenshotUtil.captureScreenshot(BaseTest.driver, result.getName());
        try {
            test.addScreenCaptureFromPath(path);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onFinish(
            ITestContext context) {
        extent.flush();
    }
}