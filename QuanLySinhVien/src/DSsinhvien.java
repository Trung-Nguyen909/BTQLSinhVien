import java.text.Collator;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class DSsinhvien {
    List<Sinhvien> dsSinhVien = new ArrayList<>();
    public DSsinhvien(){
        dsSinhVien.add(new Sinhvien("Nguyễn Văn An", "CNTT1", "Nam", 8.5));
        dsSinhVien.add(new Sinhvien("Trần Thị Bình", "CNTT2", "Nữ", 7.8));
        dsSinhVien.add(new Sinhvien("Lê Minh Châu", "CNTT1", "Nam", 9.0));
        dsSinhVien.add(new Sinhvien("Phạm Thu Cúc", "CNTT3", "Nữ", 6.7));
        dsSinhVien.add(new Sinhvien("Hoàng Văn Dũng", "CNTT2", "Nam", 7.2));
        dsSinhVien.add(new Sinhvien("Ngô Thị Hà", "CNTT1", "Nữ", 8.9));
        dsSinhVien.add(new Sinhvien("Đinh Văn Hòa", "CNTT3", "Nam", 5.6));
        dsSinhVien.add(new Sinhvien("Bùi Thị Hương", "CNTT1", "Nữ", 9.4));
        dsSinhVien.add(new Sinhvien("Võ Thành Long", "CNTT2", "Nam", 7.0));
        dsSinhVien.add(new Sinhvien("Phan Quỳnh Mai", "CNTT3", "Nữ", 8.3));
        dsSinhVien.add(new Sinhvien("Đỗ Văn Nam", "CNTT1", "Nam", 6.9));
        dsSinhVien.add(new Sinhvien("Nguyễn Thị Nga", "CNTT2", "Nữ", 8.1));
        dsSinhVien.add(new Sinhvien("Trần Văn Phúc", "CNTT3", "Nam", 7.5));
        dsSinhVien.add(new Sinhvien("Phạm Hồng Sơn", "CNTT1", "Nam", 8.8));
        dsSinhVien.add(new Sinhvien("Lê Thị Trang", "CNTT2", "Nữ", 9.1));
        dsSinhVien.add(new Sinhvien("Nguyễn Minh Tuấn", "CNTT3", "Nam", 5.8));
        dsSinhVien.add(new Sinhvien("Vũ Thị Vân", "CNTT1", "Nữ", 8.0));
        dsSinhVien.add(new Sinhvien("Trần Anh Việt", "CNTT2", "Nam", 7.4));
        dsSinhVien.add(new Sinhvien("Phạm Mỹ Duyên", "CNTT3", "Nữ", 9.0));
        dsSinhVien.add(new Sinhvien("Ngô Quốc Khánh", "CNTT1", "Nam", 6.5));
    }
    public void inthongtin(){
        for(Sinhvien sv:dsSinhVien){
            System.out.println("---------------Danh sách sinh viên---------------");
            System.out.println("Tên: "+sv.getTen());
            System.out.println("Lớp: "+sv.getLop());
            System.out.println("Giới tính: "+sv.getGioitinh());
            System.out.println("Điểm: "+sv.getDiem());
        }
    }
    public static String layTen(String hoTen) {
        String[] parts = hoTen.trim().split("\\s+");
        return parts[parts.length - 1];
    }
    public  void SapXepSV(){
        Collator collator = Collator.getInstance(new Locale("vi", "VN"));
        dsSinhVien.sort((a, b) -> {
            int cmp = collator.compare(layTen(a.getTen()), layTen(b.getTen()));
            if (cmp == 0) {
                return collator.compare(a.getTen(), b.getTen());
            }
            return cmp;
        });
    }
    public void Timkiem(){
        double diemmax = dsSinhVien.get(0).getDiem();
        for (Sinhvien sv:dsSinhVien) if(sv.getDiem() >diemmax) diemmax = sv.getDiem();
        for (Sinhvien sv:dsSinhVien)
            if (sv.getDiem() == diemmax){
                System.out.println("---------------Sinh viên điểm cao nhất---------------");
                System.out.println("Tên: "+sv.getTen());
                System.out.println("Lớp: "+sv.getLop());
                System.out.println("Giới tính: "+sv.getGioitinh());
                System.out.println("Điểm: "+sv.getDiem());
            }
    }
    public void DiemTB(){
        double diemtb = 0;
        for (Sinhvien sv:dsSinhVien){
            diemtb += sv.getDiem();
        }
        diemtb = diemtb/dsSinhVien.size();
        System.out.printf("Điểm đầu vào trung bình: %.2f%n", diemtb);
    }
    public void ThemdsSinhvien(){
        Scanner sc=new Scanner(System.in);
        System.out.print("Nhập tên: ");
        String ten = sc.nextLine();

        System.out.print("Nhập lớp: ");
        String lop = sc.nextLine();

        System.out.print("Nhập giới tính: ");
        String gioiTinh = sc.nextLine();

        System.out.print("Nhập điểm: ");
        double diem = sc.nextDouble();
        Sinhvien sv = new Sinhvien(ten,lop,gioiTinh,diem);
        dsSinhVien.add(sv);
    }

}


