package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class HomePage {

    private final Page page;
    private final Locator timeLink;

    public HomePage(Page page) {
        this.page = page;
        this.timeLink = page.getByRole(AriaRole.LINK,
                new Page.GetByRoleOptions().setName("Time"));
    }

    public void clickTimeLink() {
        timeLink.click();
    }
}