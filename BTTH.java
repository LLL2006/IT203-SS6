public class BTTH {
    static class BankAccount {
        private String accountNumber;
        private String accountHolder;
        private double balance;

        public BankAccount() {
            this.accountNumber = "Chưa xác định";
            this.accountHolder = "Vô danh";
            this.balance = 0.0;
        }

        public BankAccount(String accountNumber, String accountHolder, double balance) {
            this.accountNumber = accountNumber;
            this.accountHolder = accountHolder;
            setBalance(balance);
        }

        public String getAccountNumber() { return accountNumber; }
        public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }

        public String getAccountHolder() { return accountHolder; }
        public void setAccountHolder(String accountHolder) { this.accountHolder = accountHolder; }

        public double getBalance() { return balance; }

        public void setBalance(double balance) {
            if (balance >= 0) {
                this.balance = balance;
            } else {
                System.out.println("Lỗi: Số dư không thể âm");
            }
        }

        public void deposit(double amount) {
            if (amount > 0) {
                this.balance += amount;
                System.out.println("=> Đã nạp " + amount + " vào tài khoản " + accountNumber);
            }
        }

        public void withdraw(double amount) {
            if (amount > 0 && amount <= this.balance) {
                this.balance -= amount;
                System.out.println("=> Đã rút " + amount + " từ tài khoản " + accountNumber);
            } else {
                System.out.println("=> Rút tiền thất bại (Số tiền không hợp lệ hoặc vượt quá số dư)");
            }
        }

        public void displayInfo() {
            System.out.println("Số TK: " + accountNumber);
            System.out.println("Chủ TK: " + accountHolder);
            System.out.println("Số dư hiện tại: " + balance + " VND");
        }
    }

    public static void main(String[] args) {
        BankAccount acc1 = new BankAccount("TK001", "Nguyễn Văn Lợi", 1000000.0);
        BankAccount acc2 = new BankAccount();

        acc2.setAccountNumber("TK002");
        acc2.setAccountHolder("Trần Thị Bình");
        acc2.setBalance(500000.0);

        acc1.displayInfo();
        acc1.deposit(200000.0);
        acc1.withdraw(300000.0);
        acc1.displayInfo();

        acc2.displayInfo();
        acc2.withdraw(700000.0);
        acc2.displayInfo();
    }
}