package StudentManagerSystem;
import StudentManagerSystem.controller.StudentManager;
import StudentManagerSystem.model.Student;

import java.util.Scanner;

public class MainApp {
    static Scanner sc = new Scanner(System.in);
    static StudentManager manager = new StudentManager(100);

    public static void main(String[] args) {
        int ch;
        do {
            menu();
            ch = Integer.parseInt(sc.nextLine());
            switch (ch) {
                case 1: them(); break;
                case 2: manager.hienThi(); break;
                case 3: tim(); break;
                case 4: capNhat(); break;
                case 5: xoa(); break;
                case 6: tinhDTB(); break;
                case 7: sapXep(); break;
                case 8: manager.thongKe(); break;
            }
        } while (ch != 9);
    }

    static void menu() {
        System.out.println("===== QUẢN LÝ SINH VIÊN =====");
        System.out.println("1. Thêm sinh viên");
        System.out.println("2. Hiển thị danh sách");
        System.out.println("3. Tìm kiếm");
        System.out.println("4. Cập nhật");
        System.out.println("5. Xóa");
        System.out.println("6. Tính ĐTB & xếp loại");
        System.out.println("7. Sắp xếp");
        System.out.println("8. Thống kê");
        System.out.println("9. Thoát");
        System.out.print("Chọn: ");
    }

    static void them() {
        try {
            System.out.print("Mã SV: "); String ma = sc.nextLine();
            System.out.print("Họ tên: "); String ten = sc.nextLine();
            System.out.print("Tuổi: "); int tuoi = Integer.parseInt(sc.nextLine());
            if (tuoi < 18 || tuoi > 30) throw new Exception();
            System.out.print("Giới tính: "); String gt = sc.nextLine();
            System.out.print("Toán: "); double t = Double.parseDouble(sc.nextLine());
            System.out.print("Lý: "); double l = Double.parseDouble(sc.nextLine());
            System.out.print("Hóa: "); double h = Double.parseDouble(sc.nextLine());
            if (t < 0 || t > 10 || l < 0 || l > 10 || h < 0 || h > 10) throw new Exception();

            Student s = new Student(ma, ten, tuoi, gt, t, l, h);
            System.out.println(manager.them(s) ? "Thêm thành công" : "Trùng mã / đầy");
        } catch (Exception e) {
            System.out.println("Dữ liệu không hợp lệ");
        }
    }

    static void tim() {
        System.out.print("1. Theo mã | 2. Theo tên: ");
        int c = Integer.parseInt(sc.nextLine());
        if (c == 1) {
            Student s = manager.timTheoMa(sc.nextLine());
            if (s != null) s.hienThi(); else System.out.println("Không tìm thấy");
        } else {
            manager.timTheoTen(sc.nextLine());
        }
    }

    static void capNhat() {
        Student s = manager.timTheoMa(sc.nextLine());
        if (s == null) return;
        System.out.print("Tên mới: "); s.setHoTen(sc.nextLine());
        System.out.print("Tuổi mới: "); s.setTuoi(Integer.parseInt(sc.nextLine()));
        System.out.print("Toán Lý Hóa: ");
        s.setDiem(Double.parseDouble(sc.nextLine()), Double.parseDouble(sc.nextLine()), Double.parseDouble(sc.nextLine()));
    }

    static void xoa() {
        System.out.print("Mã SV cần xóa: ");
        System.out.println(manager.xoa(sc.nextLine()) ? "Đã xóa" : "Không tìm thấy");
    }

    static void tinhDTB() {
        Student s = manager.timTheoMa(sc.nextLine());
        if (s != null) s.hienThi();
    }

    static void sapXep() {
        System.out.print("1. Theo DTB | 2. Theo tên: ");
        int c = Integer.parseInt(sc.nextLine());
        if (c == 1) manager.sapXepTheoDTB(); else manager.sapXepTheoTen();
    }
}
