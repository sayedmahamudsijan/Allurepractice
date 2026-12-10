import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ShoppingCartStepsTest {

    @Test
    public void checkoutTest() {

        Allure.step("Starting checkout test");

        int price = 100;
        int quantity = 2;
        int discount = 20;

        int finalPrice = Allure.step("Process shopping cart", () -> {

            int subtotal = calculateSubtotal(price, quantity);

            Allure.step("Verify subtotal", () -> {
                Assert.assertEquals(subtotal, 200);
            });

            return Allure.step("Apply discount", () -> {
                return subtotal - discount;
            });

        });

        Allure.step("Verify final price", () -> {
            Assert.assertEquals(finalPrice, 180);
        });

        Allure.step("Checkout test completed");
    }

    @Step("Calculate subtotal: {price} x {quantity}")
    public int calculateSubtotal(int price, int quantity) {
        return price * quantity;
    }
}