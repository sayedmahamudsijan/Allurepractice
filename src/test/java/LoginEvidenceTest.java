import io.qameta.allure.Allure;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class LoginEvidenceTest {

    @Test
    public void loginTest () throws IOException {
        String actual = "Login successful";
        Allure.attachment("login response",actual);
        try (InputStream image = Files.newInputStream(Paths.get("screenshot_81.png"))){
            Allure.attachment("screenshot_81.png",image);
        }
        Assert.assertEquals(actual,"Login successful");
    }
}
