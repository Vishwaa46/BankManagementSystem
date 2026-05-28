import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BankDAO bank = new BankDAO();

        while(true) {

            System.out.println("\n1.Create Account");
            System.out.println("2.Deposit");
            System.out.println("3.Withdraw");
            System.out.println("4.Check Balance");
            System.out.println("5.Exit");

            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch(choice) {

                case 1:

                    System.out.print("Account No: ");
                    int accNo = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Balance: ");
                    double bal = sc.nextDouble();

                    System.out.print("PIN: ");
                    int pin = sc.nextInt();

                    bank.createAccount(
                            accNo,
                            name,
                            bal,
                            pin);

                    break;

                case 2:

                    System.out.print("Account No: ");
                    int dAcc = sc.nextInt();

                    System.out.print("Amount: ");
                    double amt = sc.nextDouble();

                    bank.deposit(dAcc, amt);

                    break;

                case 3:

                    System.out.print("Account No: ");
                    int wAcc = sc.nextInt();

                    System.out.print("Amount: ");
                    double wAmt = sc.nextDouble();

                    bank.withdraw(wAcc, wAmt);

                    break;

                case 4:

                    System.out.print("Account No: ");
                    int cAcc = sc.nextInt();

                    bank.checkBalance(cAcc);

                    break;

                case 5:

                    System.exit(0);
            }
        }
    }
}