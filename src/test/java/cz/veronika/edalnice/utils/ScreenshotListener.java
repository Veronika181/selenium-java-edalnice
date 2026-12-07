package cz.veronika.edalnice.utils;

import cz.veronika.edalnice.tests.BaseTest;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

/** Při selhání testu uloží screenshot do target/screenshots/. */
public class ScreenshotListener implements ITestListener {

    private static final Path DIR = Path.of("target", "screenshots");

    @Override
    public void onTestFailure(ITestResult result) {
        WebDriver driver = BaseTest.driver();
        if (!(driver instanceof TakesScreenshot screenshotTaker)) {
            return;
        }
        try {
            Files.createDirectories(DIR);
            String name = result.getTestClass().getRealClass().getSimpleName()
                    + "_" + result.getMethod().getMethodName()
                    + "_" + System.currentTimeMillis() + ".png";
            Path source = screenshotTaker.getScreenshotAs(OutputType.FILE).toPath();
            Files.copy(source, DIR.resolve(name), StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            System.err.println("Screenshot se nepodařilo uložit: " + e.getMessage());
        }
    }
}
