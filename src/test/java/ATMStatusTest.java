import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.Test;

public class ATMStatusTest {

    @Test
    public void withdrawalTest() {

        int balance = 1000;
        int amount = 300;

        int actual = balance - amount;

        Assert.assertEquals(actual, 700);
    }

    @Test
    public void balanceVerificationTest() {

        int actual = 700;
        int expected = 700;

        Assert.assertEquals(actual, expected);
    }

    @Test
    public void depositTest() {

        throw new SkipException("Deposit functionality unavailable");
    }

    @Test
    public void accountInformationTest() {

        String account = null;

        System.out.println(account.length());
    }
}