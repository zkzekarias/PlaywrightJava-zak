package base;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import Utils.ExtentManager;
import Utils.ScreenshotUtil;

public class BaseTest {

    protected Playwright playwright;
    protected Browser browser;
    protected Page page;

    protected static ExtentReports extent;
    protected static ExtentTest test;

    @BeforeSuite
    public void initExtent() {
        extent = ExtentManager.getInstance();
    }

    @BeforeMethod
    public void setUp() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions()
                        .setHeadless(false)
                        .setSlowMo(1000));
        page = browser.newPage();
        page.setDefaultTimeout(30000); // changed from 4000 to 30000ms
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        try {
            if (test != null) {
                if (result.getStatus() == ITestResult.FAILURE) {
                    if (page != null && !page.isClosed()) {
                        String screenshotPath = ScreenshotUtil.takeFailureScreenshot(page, result.getName());
                        test.fail(result.getThrowable());
                        test.addScreenCaptureFromPath(screenshotPath, "Failure Screenshot");
                    } else {
                        test.fail(result.getThrowable());
                    }
                } else if (result.getStatus() == ITestResult.SUCCESS) {
                    if (page != null && !page.isClosed()) {
                        String screenshotPath = ScreenshotUtil.takeScreenshot(page, result.getName());
                        test.pass("Test Passed");
                        test.addScreenCaptureFromPath(screenshotPath, "Pass Screenshot");
                    } else {
                        test.pass("Test Passed");
                    }
                } else {
                    test.skip("Test Skipped");
                }
            }
        } catch (Exception e) {
            System.out.println("Screenshot/Report error: " + e.getMessage());
        } finally {
            extent.flush();
            if (page != null)       page.close();
            if (browser != null)    browser.close();
            if (playwright != null) playwright.close();
        }
    }

    @AfterSuite
    public void flushExtent() {
        if (extent != null)
            extent.flush();
    }
}