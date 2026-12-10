import io.qameta.allure.Attachment;
import org.testng.annotations.Test;

public class AttachmentTest {

    @Test
    public void attachmentTest() {
        attachLog();
    }

    @Attachment(value = "Execution Log", type = "text/plain")
    public String attachLog() {
        return "Test executed successfully";
    }
}