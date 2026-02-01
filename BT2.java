public class BT2 {
    static class Account {
        private String username;
        private String password;
        private String email;

        public Account(String username, String password, String email) {
            this.username = username;
            this.password = password;
            this.email = email;
        }

        public void changePassword(String oldPassword, String newPassword) {
            if (this.password.equals(oldPassword)) {
                this.password = newPassword;
                System.out.println("Đổi mật khẩu thành công cho user: " + username);
            } else {
                System.out.println("Mật khẩu cũ không chính xác");
            }
        }

        public void displayInfo() {
            System.out.println("Tên đăng nhập: " + username);
            System.out.println("Email: " + email);
            System.out.println("Mật khẩu: ********");
        }
    }

    public static void main(String[] args) {
        Account user1 = new Account("loi_java", "123456", "loi@example.com");

        System.out.println("\nThông tin ban đầu:");
        user1.displayInfo();

        System.out.println("\nThực hiện đổi mật khẩu:");

        user1.changePassword("654321", "newPass99");

        user1.changePassword("123456", "loiDepTrai2026");

        System.out.println("\nThông tin sau khi cập nhật:");
        user1.displayInfo();
    }
}