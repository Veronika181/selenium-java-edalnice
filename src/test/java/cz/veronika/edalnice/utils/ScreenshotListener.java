package cz.veronika.edalnice.utils;

import cz.veronika.edalnice.tests.BaseTest;
import io.qameta.allure.listener.TestLifecycleListener;
import io.qameta.allure.model.Attachment;
import io.qameta.allure.model.Status;
import io.qameta.allure.model.TestResult;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

/**
 * Při selhání testu uloží screenshot do target/screenshots/ a přiloží ho do Allure reportu.
 *
 * <p>Jde o háček Allure (registrovaný v META-INF/services), ne o TestNG listener:
 * volá se těsně před ukončením testu v Allure, takže se screenshot zapíše přímo k výsledku testu.
 */
public class ScreenshotListener implements TestLifecycleListener {

    private static final Path DIR = Path.of("target", "screenshots");
    private static final Path ALLURE_RESULTS =
            Path.of(System.getProperty("allure.results.directory", "target/allure-results"));

    @Override
    public void beforeTestStop(TestResult result) {
        if (result.getStatus() != Status.FAILED && result.getStatus() != Status.BROKEN) {
            return;
        }
        WebDriver driver = BaseTest.driver();
        if (!(driver instanceof TakesScreenshot screenshotTaker)) {
            return;
        }
        try {
            byte[] png = screenshotTaker.getScreenshotAs(OutputType.BYTES);
            Files.createDirectories(DIR);
            String name = result.getName() + "_" + System.currentTimeMillis() + ".png";
            Files.write(DIR.resolve(name), png);
            String source = UUID.randomUUID() + "-attachment.png";
            Files.createDirectories(ALLURE_RESULTS);
            Files.write(ALLURE_RESULTS.resolve(source), png);
            result.getAttachments().add(new Attachment()
                    .setName("Screenshot při selhání")
                    .setType("image/png")
                    .setSource(source));
        } catch (IOException | RuntimeException e) {
            System.err.println("Screenshot se nepodařilo pořídit: " + e.getMessage());
        }
    }
}
