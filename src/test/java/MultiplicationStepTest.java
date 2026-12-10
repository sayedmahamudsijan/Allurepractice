import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import org.testng.Assert;
import org.testng.annotations.Test;

public class MultiplicationStepTest {

    @Test
    public void multiplicationTest(){
        Allure.step("Starting multiplication test");
        int result = multiply(4,5);

        Allure.step("perform multiplication", () -> {
            Assert.assertEquals(result, 20);
        });
        Allure.step("completed the test");
    }

    @Step("multiplying two numbers")
    public int multiply(int a, int b){
        return a*b;
    }

}
