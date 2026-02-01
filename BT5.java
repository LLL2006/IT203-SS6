public class BT5 {
    static class Book {
        private String title;
        private String author;
        private double price;

        public Book(String title, String author, double price) {
            this.title = title;
            this.author = author;
            this.price = price;
        }

        public void displayInfo() {
            System.out.println("Tên sách: " + this.title);
            System.out.println("Tác giả:  " + this.author);
            System.out.println("Giá bán:  " + this.price + " VNĐ");
        }
    }

    public static void main(String[] args) {
        Book book1 = new Book("Lập trình Java", "Nguyễn Văn Lợi", 150000.0);
        Book book2 = new Book("Dữ liệu cấu trúc", "Trần Thị Bình", 120000.0);

        book1.displayInfo();
        book2.displayInfo();
    }
}