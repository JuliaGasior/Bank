//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class AccountTest {
    public AccountTest() {
    }

    @Test
    void testAccount() {
        Owner o = new Owner("name", "street", "00-000", "city");
        Account a = new Account(o, (double)0.0F);
        Assertions.assertEquals(101, a.getNumber());
        Assertions.assertEquals((double)0.0F, a.getBalance());
    }

    @Test
    void testDeposit() {
        Account a = new Account("Jan", (double)0.0F);
        a.deposit((double)1000.0F);
        Assertions.assertEquals((double)1000.0F, a.getBalance());
        Assertions.assertFalse(a.canWithdraw((double)2000.0F));
    }

    @Test
    void testException() {
        Account a = new Account("Jan", (double)0.0F);
        Assertions.assertThrows(InsufficientFundsException.class, () -> a.withdraw((double)2000.0F));
    }

    @Test
    void testTransfer() {
        Account a1 = new Account("A", (double)0.0F);
        Account a2 = new Account("B", (double)0.0F);
        a1.deposit((double)1000.0F);
        a1.transfer(a2, (double)500.0F);
        Assertions.assertEquals((double)500.0F, a1.getBalance());
        Assertions.assertEquals((double)500.0F, a2.getBalance());
    }
}