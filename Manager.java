public class Manager {

    public static void showStats() {

        System.out.println("Total Accounts: " + Bank.accounts.size());

        double total = 0;

        for (Account a : Bank.accounts) {
            total += a.balance;
        }

        System.out.println("Total Bank Balance: ₹" + total);
    }

    public static void listAccounts() {

        for (Account a : Bank.accounts) {

            System.out.println(
                    "Account: " + a.accountNumber +
                    " Balance: ₹" + a.balance);
        }
    }

    // Bubble Sort (DSA CO1)
    public static void sortAccounts() {

        int n = Bank.accounts.size();

        for (int i = 0; i < n - 1; i++) {

            for (int j = 0; j < n - i - 1; j++) {

                if (Bank.accounts.get(j).balance >
                        Bank.accounts.get(j + 1).balance) {

                    Account temp = Bank.accounts.get(j);

                    Bank.accounts.set(j, Bank.accounts.get(j + 1));

                    Bank.accounts.set(j + 1, temp);
                }
            }
        }

        System.out.println("Accounts sorted by balance");
    }

    public static void deleteAccount(int acc) {

        Account a = Bank.findAccount(acc);

        if (a != null) {

            Bank.accounts.remove(a);

            System.out.println("Account Deleted");
        } else {
            System.out.println("Account Not Found");
        }
    }
}