import java.util.Scanner;

public class BankApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BankService service = new BankService();

        while (true) {
            System.out.println("\n===== BANKING SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Check Balance");
            System.out.println("5. Display All Accounts");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            try {
                switch (choice) {

                    case 1:
                        System.out.print("Enter Account Number: ");
                        int accNo = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter Account Holder Name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter Initial Balance: ");
                        double bal = sc.nextDouble();
                        service.createAccount(accNo, name, bal);
                        break;

                    case 2:
                        System.out.print("Enter Account Number: ");
                        accNo = sc.nextInt();
                        BankAccount acc = service.getAccount(accNo);
                        if (acc != null) {
                            System.out.print("Enter deposit amount: ");
                            double amount = sc.nextDouble();
                            acc.deposit(amount);
                            System.out.println("Amount deposited successfully.");
                        } else {
                            System.out.println("Account not found.");
                        }
                        break;

                    case 3:
                        System.out.print("Enter Account Number: ");
                        accNo = sc.nextInt();
                        acc = service.getAccount(accNo);
                        if (acc != null) {
                            System.out.print("Enter withdrawal amount: ");
                            double amount = sc.nextDouble();
                            acc.withdraw(amount);
                            System.out.println("Amount withdrawn successfully.");
                        } else {
                            System.out.println("Account not found.");
                        }
                        break;

                    case 4:
                        System.out.print("Enter Account Number: ");
                        accNo = sc.nextInt();
                        acc = service.getAccount(accNo);
                        if (acc != null) {
                            System.out.println("Current Balance: ₹" + acc.getBalance());
                        } else {
                            System.out.println("Account not found.");
                        }
                        break;

                    case 5:
                        service.displayAllAccounts();
                        break;

                    case 6:
                        System.out.println("Thank you for using Banking System.");
                        sc.close();
                        System.exit(0);

                    default:
                        System.out.println("Invalid choice.");
                }
            } catch (InvalidAmountException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
