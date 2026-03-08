import java.util.HashMap;
import java.util.Map;

public class Bank {
    private final Map<String, Account> accounts = new HashMap<>();

    public Bank() {
        seedDemoAccounts();
    }

    private void seedDemoAccounts() {
        accounts.put("user1", new Account("user1", 1234, 1000.00));
        accounts.put("user2", new Account("user2", 5678, 500.00));
    }

    public Account authenticate(String username, int pin) {
        Account account = accounts.get(username);
        if (account == null) return null;
        return account.checkPin(pin) ? account : null;
    }

    public boolean userExists(String username) {
        return accounts.containsKey(username);
    }
}