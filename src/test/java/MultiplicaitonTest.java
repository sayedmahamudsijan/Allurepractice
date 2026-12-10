import io.qameta.allure.*;
import jdk.jfr.Description;
import org.testng.Assert;
import org.testng.annotations.Test;

public class MultiplicaitonTest {


    @Test
    @Description("multiplication fo two numbers")
    @Severity(SeverityLevel.NORMAL)
    @Owner("sayed")
    @Issue("BUG-02")
    @TmsLink("TC-102")
    public void multiplication(){
        int result = 5*4;
        Assert.assertEquals(result,20);
    }
}
