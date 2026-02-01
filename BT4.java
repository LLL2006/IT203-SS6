public class BT4 {
    static class Employee {
        private String id;
        private String name;
        private double salary;

        public Employee() {
            this.id = "Chưa có mã";
            this.name = "Chưa có tên";
            this.salary = 0.0;
        }

        public Employee(String id, String name) {
            this.id = id;
            this.name = name;
            this.salary = 0.0;
        }

        public Employee(String id, String name, double salary) {
            this.id = id;
            this.name = name;
            this.salary = salary;
        }

        public void displayInfo() {
            System.out.println("---------------------------");
            System.out.println("Mã NV: " + id);
            System.out.println("Tên NV: " + name);
            System.out.println("Lương: " + salary + " VNĐ");
        }
    }
    public static void main(String[] args) {

        Employee emp1 = new Employee();
        Employee emp2 = new Employee("NV001", "Nguyễn Văn A");
        Employee emp3 = new Employee("NV002", "Trần Thị B", 15000000.0);

        emp1.displayInfo();
        emp2.displayInfo();
        emp3.displayInfo();
    }
}