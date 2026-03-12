import java.util.*;

public class Bank {

    static ArrayList<Account> accounts = new ArrayList<>();

    static HashMap<Integer, Queue<Transaction>> history = new HashMap<>();

    static HashMap<Integer, Stack<Transaction>> undoStack = new HashMap<>();

    static int generateAccountNumber() {
        Random r = new Random();
        return 100000000 + r.nextInt(900000000);
    }

    public static void createAccount(int pin) {

        int acc = generateAccountNumber();

        Account newAcc = new Account(acc, pin);

        accounts.add(newAcc);

        history.put(acc, new LinkedList<>());

        undoStack.put(acc, new Stack<>());

        System.out.println("Account Created");
        System.out.println("Account Number: " + acc);
    }

    // Linear Search
    public static Account findAccount(int acc) {

        for (Account a : accounts) {
            if (a.accountNumber == acc) {
                return a;
            }
        }

        return null;
    }

    public static void deposit(Account acc, double amt) {

        acc.balance += amt;

        Transaction t = new Transaction("Deposit", amt);

        history.get(acc.accountNumber).add(t);

        undoStack.get(acc.accountNumber).push(t);

        System.out.println("Transaction Successful");
        System.out.println("Balance: ₹" + acc.balance);
    }

    public static void withdraw(Account acc, double amt) {

        if (amt > acc.balance) {
            System.out.println("Insufficient balance");
            return;
        }

        acc.balance -= amt;

        Transaction t = new Transaction("Withdraw", amt);

        history.get(acc.accountNumber).add(t);

        undoStack.get(acc.accountNumber).push(t);

        System.out.println("Transaction Successful");
        System.out.println("Balance: ₹" + acc.balance);
    }

    // STACK undo
    public static void undo(Account acc) {

        Stack<Transaction> stack = undoStack.get(acc.accountNumber);

        if (stack.isEmpty()) {
            System.out.println("No transaction to undo");
            return;
        }

        Transaction last = stack.pop();

        if (last.type.equals("Deposit")) {
            acc.balance -= last.amount;
        } else {
            acc.balance += last.amount;
        }

        System.out.println("Last transaction undone");
        System.out.println("Balance: ₹" + acc.balance);
    }

    public static void showHistory(Account acc) {

        Queue<Transaction> q = history.get(acc.accountNumber);

        for (Transaction t : q) {
            System.out.println(t);
        }
    }
}