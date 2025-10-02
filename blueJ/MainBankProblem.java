public class MainBankProblem {
    public static void main(String[] args) {
        BankAccount myAccount; // Declaration
        Person jane;
        jane = new Person("Jane", "Jane's address"); // Creation
        myAccount = new BankAccount(jane, 100);
        System.out.println(myAccount); // Use

        System.out.println();
        System.out.println("Let's play with a primitive data type...");
        int whichBalance;
        whichBalance = myAccount.getBalance();
        System.out.println("whichBalance = " + whichBalance);
        System.out.println(myAccount);
        whichBalance = 0;
        System.out.println("We change the primitive data and...");
        System.out.println("whichBalance = " + whichBalance);
        System.out.println(myAccount);
        System.out.println("Jane's account does NOT change");

        System.out.println();
        System.out.println("Let's play with a user defined type...");
        System.out.println("We change the owner address and...");
        jane.set("NOT Jane's address");
        System.out.println("jane = " + jane);
        System.out.println(myAccount);
        System.out.println("Jane's account DOES change");
    }

}
