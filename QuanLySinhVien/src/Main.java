import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Hello, World!");
        DSsinhvien dSsinhvien = new DSsinhvien();

        int chon;
        do {
            System.out.println("0. Thoát\n1. In thông tin\n2. Sắp xếp danh sách sinh viên\n3. Tìm điểm đầu vào cao nhất\n4. Tính điểm trung bình\n5. Thêm sinh viên\nVui lòng chọn: ");
            chon = sc.nextInt();
            switch (chon){
                case 0: break;
                case 1: dSsinhvien.inthongtin();break;
                case 2: dSsinhvien.SapXepSV();
                    dSsinhvien.inthongtin();
                    break;
                case 3: dSsinhvien.Timkiem();break;
                case 4: dSsinhvien.DiemTB();break;
                case 5: dSsinhvien.ThemdsSinhvien();break;
            }
        }while (chon!=0);
    }
}
