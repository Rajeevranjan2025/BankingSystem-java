import java.util.HashMap;
import java.util.Map;

public class BankService {

    private Map<Integer, BankAccount> accounts = new HashMap<>();

    public void createAccount(int accNo, String name, double balance) {
        BankAccount account = new BankAccount(accNo, name, balance);
        accounts.put(accNo, account);
        System.out.println("Account created successfully.");
    }

    public BankAccount getAccount(int accNo) {
        return accounts.get(accNo);
    }

    public void displayAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts available.");
            return;
        }

        for (BankAccount acc : accounts.values()) {
            acc.displayAccountDetails();
            System.out.println("---------------------");
        }
    }
}
