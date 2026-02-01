public class BT6 {
    static class User {
        private String id;
        private String username;
        private String password;
        private String email;

        public User(String id, String username, String password, String email) {
            this.id = id;
            this.username = username;
            setPassword(password);
            setEmail(email);
        }

        public String getId() { return id; }
        public void setId(String id) { this.id = id; }

        public String getUsername() { return username; }
        public void setUsername(String username) { this.username = username; }

        public String getPassword() { return password; }

        public void setPassword(String password) {
            if (password != null && !password.trim().isEmpty()) {
                this.password = password;
            } else {
                System.out.println("Mật khẩu không được để trống!");
                this.password = "default_pass";
            }
        }

        public String getEmail() { return email; }

        public void setEmail(String email) {
            if (email != null && email.contains("@")) {
                this.email = email;
            } else {
                System.out.println("Email không hợp lệ!");
                this.email = "invalid_email";
            }
        }

        public void displayInfo() {
            System.out.println("ID:       " + id);
            System.out.println("Username: " + username);
            System.out.println("Email:    " + email);
            System.out.println("Password: ********");
        }
    }

    public static void main(String[] args) {
        User user1 = new User("U001", "loi_dev", "loi12345", "loi@java.com");

        User user2 = new User("U002", "binh_test", " ", "binh_gmail.com");

        user1.setEmail("loi_email_moi.com");

        user1.displayInfo();
        user2.displayInfo();
    }
}