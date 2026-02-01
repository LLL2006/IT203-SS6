public class BT1 {
    static class Student {
        private String id;
        private String fullName;
        private int birthYear;
        private double avgScore;

        public Student(String id, String fullName, int birthYear, double avgScore) {
            this.id = id;
            this.fullName = fullName;
            this.birthYear = birthYear;
            this.avgScore = avgScore;
        }

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public void displayInfo() {
            System.out.println("\nMã SV: " + id);
            System.out.println("Họ tên: " + fullName);
            System.out.println("Năm sinh: " + birthYear);
            System.out.println("Điểm TB: " + avgScore);

        }
    }


    public static void main(String[] args) {
         Student sv1 = new Student("B2101234", "Nguyễn Văn An", 2003, 8.5);
         Student sv2 = new Student("B2105678", "Trần Thị Bình", 2004, 7.9);

        sv1.displayInfo();
        sv2.displayInfo();
    }

}
