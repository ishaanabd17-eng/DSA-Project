import java.util.*;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {

            System.out.println("\nSecure Digital Banking System");

            System.out.println("1 Customer");
            System.out.println("2 Manager");
            System.out.println("3 Exit");

            int choice = sc.nextInt();

            if (choice == 1) {

                System.out.println("1 Create Account");
                System.out.println("2 Login");

                int c = sc.nextInt();

                if (c == 1) {

                    System.out.print("Create PIN: ");
                    int pin = sc.nextInt();

                    Bank.createAccount(pin);
                }

                if (c == 2) {

                    System.out.print("Account Number: ");
                    int acc = sc.nextInt();

                    System.out.print("PIN: ");
                    int pin = sc.nextInt();

                    Account user = Bank.findAccount(acc);

                    if (user == null) {
                        System.out.println("Account not found");
                        continue;
                    }

                    if (user.pin != pin) {
                        System.out.println("Incorrect PIN");
                        continue;
                    }

                    while (true) {

                        System.out.println("\n1 Deposit");
                        System.out.println("2 Withdraw");
                        System.out.println("3 Balance");
                        System.out.println("4 History");
                        System.out.println("5 Undo Last Transaction");
                        System.out.println("6 Logout");

                        int op = sc.nextInt();

                        if (op == 1) {

                            System.out.print("Amount: ");
                            double amt = sc.nextDouble();

                            Bank.deposit(user, amt);
                        }

                        if (op == 2) {

                            System.out.print("Amount: ");
                            double amt = sc.nextDouble();

                            Bank.withdraw(user, amt);
                        }

                        if (op == 3) {
                            System.out.println("Balance ₹" + user.balance);
                        }

                        if (op == 4) {
                            Bank.showHistory(user);
                        }

                        if (op == 5) {
                            Bank.undo(user);
                        }

                        if (op == 6) {
                            break;
                        }
                    }
                }
            }

            else if (choice == 2) {

                System.out.print("Manager Password: ");
                String pass = sc.next();

                if (!pass.equals("curry30")) {
                    System.out.println("Incorrect Password");
                    continue;
                }

                Manager.showStats();

                System.out.println("1 List Accounts");
                System.out.println("2 Sort Accounts by Balance");
                System.out.println("3 Delete Account");

                int m = sc.nextInt();

                if (m == 1) {
                    Manager.listAccounts();
                }

                if (m == 2) {

                    Manager.sortAccounts();

                    Manager.listAccounts();
                }

                if (m == 3) {

                    System.out.print("Account Number: ");

                    int num = sc.nextInt();

                    Manager.deleteAccount(num);
                }
            }

            else {
                break;
            }
        }
    }
}