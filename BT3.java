public class BT3 {
    static class Product {
        private String maSP;
        private String tenSP;
        private double giaBan;

        public Product(String maSP, String tenSP, double giaBan) {
            this.maSP = maSP;
            this.tenSP = tenSP;
            setGiaBan(giaBan);
        }

        public String getMaSP() { return maSP; }
        public void setMaSP(String maSP) { this.maSP = maSP; }

        public String getTenSP() { return tenSP; }
        public void setTenSP(String tenSP) { this.tenSP = tenSP; }

        public double getGiaBan() { return giaBan; }

        public void setGiaBan(double giaBan) {
            if (giaBan > 0) {
                this.giaBan = giaBan;
            } else {
                System.out.println("Giá bán phải lớn hơn 0");
            }
        }

        public void hienThiInfo() {
            System.out.println("Mã SP: " + maSP);
            System.out.println("Tên SP: " + tenSP);
            System.out.println("Giá bán: " + giaBan + " VNĐ");
        }
    }

    public static void main(String[] args) {
        Product sp1 = new Product("P001", "Laptop Gaming", 25000000.0);
        sp1.hienThiInfo();

        sp1.setGiaBan(-500.0);

        sp1.setGiaBan(0);

        System.out.println("\nThông tin sản phẩm sau khi thử set giá sai:");
        sp1.hienThiInfo();
    }
}