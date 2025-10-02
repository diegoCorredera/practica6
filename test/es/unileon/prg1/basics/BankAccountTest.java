package es.unileon.prg1.basics;

import static org.junit.Assert.assertEquals;

import org.junit.Before;
import org.junit.Test;

public class BankAccountTest {

    BankAccount bankAccount;
    Person person;

    @Before
    public void setUp() throws Exception {
        this.person = new Person("Jane", "Jane's address");
        this.bankAccount = new BankAccount(this.person, 1000);
    }

    @Test
    public void testBankAccount() {
        BankAccount account;
        account = new BankAccount(this.person);
        assertEquals("Jane - Jane's address -> 0", account.toString());
        this.person.set("John's address");
        assertEquals("Jane - Jane's address -> 0", account.toString());
    }

    @Test
    public void testGetBalance() {
        assertEquals(1000, this.bankAccount.getBalance());
    }

    @Test
    public void testDeposit() {
        assertEquals(1000, this.bankAccount.getBalance());
        this.bankAccount.deposit(1000);
        assertEquals(2000, this.bankAccount.getBalance());
    }

    @Test
    public void testWithdraw() {
        assertEquals(1000, this.bankAccount.getBalance());
        this.bankAccount.withdraw(1000);
        assertEquals(0, this.bankAccount.getBalance());
    }

    @Test
    public void testToString() {
        assertEquals("Jane - Jane's address -> 1000", this.bankAccount.toString());
    }

}
