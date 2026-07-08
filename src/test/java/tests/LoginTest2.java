package tests;

import org.testng.SkipException;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.HomePage;
import pages.LoginPage;

public class LoginTest2 extends BaseTest {

    @Test
    public void loginTest1() {
        test = extent.createTest("Login Test 1 - Successful Login");

        LoginPage loginpage = new LoginPage(page);
        HomePage homepage = new HomePage(page);

        page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        test.info("Navigated to login page");

        loginpage.addUsername("Admin");
        test.info("Entered username: Admin");

        loginpage.addPassword("admin123");
        test.info("Entered password");

        loginpage.clickLoginButton();
        test.info("Clicked login button");

        homepage.clickTimeLink();
        test.info("Clicked Time link");

        test.info("All steps completed");
    }

    @Test
    public void loginTest2() {
        test = extent.createTest("Login Test 2 - Skipped Test");
        test.skip("Skipping this test");
        throw new SkipException("Skipping this test");
    }

    @Test
    public void loginTest3() {
        test = extent.createTest("Login Test 3 - Failed Login");

        LoginPage loginpage = new LoginPage(page);
        HomePage homepage = new HomePage(page);

        page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        test.info("Navigating to login page");

        loginpage.addUsername("Admin");
        test.info("Adding username");

        loginpage.addPassword("wrongpassword");
        test.info("Adding wrong password intentionally");

        loginpage.clickLoginButton();
        test.info("Clicked login button");

        homepage.clickTimeLink();
        test.info("Attempted to click Time link — should fail");
    }
}