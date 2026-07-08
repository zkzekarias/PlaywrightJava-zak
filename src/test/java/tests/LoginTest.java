package tests;

import org.testng.annotations.Test;
import base.BaseTest;
import pages.HomePage;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void test() {
        test = extent.createTest("Login Test");

        LoginPage loginpage = new LoginPage(page);
        HomePage homepage = new HomePage(page);

        page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        test.info("Navigated to login page");

        loginpage.addUsername("Admin");
        test.info("Entered username");

        loginpage.addPassword("admin123");
        test.info("Entered password");

        loginpage.clickLoginButton();
        test.info("Clicked login button");

        homepage.clickTimeLink();
        test.info("Clicked Time link");
    }
}