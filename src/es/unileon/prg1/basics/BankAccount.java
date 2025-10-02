package es.unileon.prg1.basics;

class BankAccount {

    private Person owner;
    private int balance;

    BankAccount(Person owner) {
        this(owner, 0);
    }

    BankAccount(Person owner, int money) {
        this.owner = owner;
        this.balance = money;
    }

    int getBalance(){
        return this.balance;
    }

    void deposit(int money) {
        balance = balance + money;
    }

    void withdraw(int money) {
        balance = balance - money;
    }

    public String toString() {
        return this.owner + " -> " + this.balance;
    }

}
