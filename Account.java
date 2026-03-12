public class Account {

    int accountNumber;
    int pin;
    double balance;
    int attempts;
    boolean locked;

    public Account(int accountNumber, int pin) {
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.balance = 0;
        this.attempts = 0;
        this.locked = false;
    }
}