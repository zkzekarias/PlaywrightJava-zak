package Utils;

import com.microsoft.playwright.Page;
import java.io.File;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ScreenshotUtil {

    private static final String SCREENSHOT_DIR = "test-output/screenshots/";
    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");

    private static void createScreenshotDir() {
        File dir = new File(SCREENSHOT_DIR);
        if (!dir.exists()) {
            dir.mkdirs();
        }
    }

    public static String takeScreenshot(Page page, String testName) {
        createScreenshotDir();
        String timestamp = LocalDateTime.now().format(FORMATTER);
        String relativePath = SCREENSHOT_DIR + testName + "_" + timestamp + ".png";
        String absolutePath = System.getProperty("user.dir") + "/" + relativePath;

        page.screenshot(new Page.ScreenshotOptions()
                .setPath(Paths.get(relativePath))
                .setFullPage(true));

        return absolutePath;
    }

    public static String takeFailureScreenshot(Page page, String testName) {
        createScreenshotDir();
        String timestamp = LocalDateTime.now().format(FORMATTER);
        String relativePath = SCREENSHOT_DIR + "FAILED_" + testName + "_" + timestamp + ".png";
        String absolutePath = System.getProperty("user.dir") + "/" + relativePath;

        page.screenshot(new Page.ScreenshotOptions()
                .setPath(Paths.get(relativePath))
                .setFullPage(true));

        return absolutePath;
    }
}