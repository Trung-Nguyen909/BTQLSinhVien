public class Sinhvien {
    String ten, lop, gioitinh;
    double diem;


    public Sinhvien(String ten, String lop, String gioitinh, double diem) {
        this.ten = ten;
        this.lop = lop;
        this.gioitinh = gioitinh;
        this.diem = diem;
    }

    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public String getLop() {
        return lop;
    }

    public void setLop(String lop) {
        this.lop = lop;
    }

    public String getGioitinh() {
        return gioitinh;
    }

    public void setGioitinh(String gioitinh) {
        this.gioitinh = gioitinh;
    }

    public double getDiem() {
        return diem;
    }

    public void setDiem(double diem) {
        this.diem = diem;
    }
}
