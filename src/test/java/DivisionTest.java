import io.qameta.allure.Allure;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DivisionTest {

    @Test
    @Epic("Calculator Application")
    @Feature("Arithmetic operation")
    @Story("Division")
    public void division(){

        Allure.label("parentSuite","Calculator Test");
        Allure.suite("New feature tests");
        Allure.label("subSuite", "Arithmetic test");

        int result = 20/4;
        Assert.assertEquals(result, 5);
    }
}
