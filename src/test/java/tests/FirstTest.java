package tests;

import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import base.BaseTest;

public class FirstTest extends BaseTest {

	@Test
	public void verifyTitle() {
	    test = extent.createTest("Verify Title Test");

	    page.navigate("https://google.com/ncr");
	    test.info("Navigated to Google");

	    if (page.isVisible("button:has-text('Accept all')")) {
	        page.click("button:has-text('Accept all')");
	    }

	    System.out.println("The Page Title is : " + page.title());
	    test.info("Page title: " + page.title());
	}

	public static void main(String[] args) {

		try (Playwright playwright = Playwright.create()) {

			Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
			Page page = browser.newPage();
			page.navigate("https://google.com");

			System.out.println("The Page Title is : " + page.title());
			browser.close();
		}
	}
}