import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FirstTest {

    @Test
    @Epic("Calculator Application")
    @Feature("Arithmetic Operations")
    @Story("Addition")
    public void additionTest() {

        Allure.label("parentSuite", "Calculator Tests");
        Allure.suite("Regression Tests");
        Allure.label("subSuite", "Arithmetic Tests");

        Assert.assertEquals(5 + 5, 10);
    }
}