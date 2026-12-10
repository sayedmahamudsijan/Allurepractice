import io.qameta.allure.Step;
import org.testng.Assert;
import org.testng.annotations.Test;

public class StepTest {

    @Test
    public void calculatorTest() {
        int result = addNumbers(5, 5);
        verifyResult(result, 10);
    }

    @Step("Add {a} and {b}")
    public int addNumbers(int a, int b) {
        return a + b;
    }

    @Step("Verify result is {expected}")
    public void verifyResult(int actual, int expected) {
        Assert.assertEquals(actual, expected);
    }
}