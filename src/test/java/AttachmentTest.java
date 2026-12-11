import io.qameta.allure.Attachment;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import javax.imageio.ImageIO;

public class AttachmentTest {

    @Test
    public void attachmentTest() {
        attachLog();
        Assert.assertEquals(100, 200);
    }

    @Attachment(value = "Execution Log", type = "text/plain")
    public String attachLog() {
        return "Test execution started";
    }

    @AfterMethod(alwaysRun = true)
    public void captureFailure(ITestResult result) throws Exception {
        if (result.getStatus() == ITestResult.FAILURE) {
            takeScreenshot();
        }
    }

    @Attachment(value = "Failure Screenshot", type = "image/png")
    public byte[] takeScreenshot() throws Exception {

        BufferedImage screenshot = new Robot().createScreenCapture(
                new Rectangle(Toolkit.getDefaultToolkit().getScreenSize())
        );

        ByteArrayOutputStream output = new ByteArrayOutputStream();

        ImageIO.write(screenshot, "png", output);

        return output.toByteArray();
    }
}