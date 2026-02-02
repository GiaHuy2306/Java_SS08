package StudentManagerSystem.controller;

import StudentManagerSystem.model.Student;

public class StudentManager {
    private Student[] ds;
    private int count;

    public StudentManager(int size) {
        ds = new Student[size];
        count = 0;
    }

    public boolean them(Student s) {
        if (count == ds.length || timTheoMa(s.getMaSV()) != null)
            return false;
        ds[count++] = s;
        return true;
    }

    public Student timTheoMa(String ma) {
        for (int i = 0; i < count; i++)
            if (ds[i].getMaSV().equalsIgnoreCase(ma))
                return ds[i];
        return null;
    }

    public void timTheoTen(String key) {
        boolean found = false;
        for (int i = 0; i < count; i++) {
            if (ds[i].getHoTen().toLowerCase().contains(key.toLowerCase())) {
                ds[i].hienThi();
                found = true;
            }
        }
        if (!found) System.out.println("Không tìm thấy sinh viên");
    }

    public boolean xoa(String ma) {
        for (int i = 0; i < count; i++) {
            if (ds[i].getMaSV().equalsIgnoreCase(ma)) {
                for (int j = i; j < count - 1; j++)
                    ds[j] = ds[j + 1];
                ds[--count] = null;
                return true;
            }
        }
        return false;
    }

    public void hienThi() {
        System.out.printf("%-8s %-20s %-5s %-10s %-6s %-12s%n",
                "MaSV", "HoTen", "Tuoi", "GioiTinh", "DTB", "XepLoai");
        for (int i = 0; i < count; i++) ds[i].hienThi();
    }

    // Bubble sort theo DTB giảm
    public void sapXepTheoDTB() {
        for (int i = 0; i < count - 1; i++)
            for (int j = 0; j < count - i - 1; j++)
                if (ds[j].getDiemTB() < ds[j + 1].getDiemTB()) {
                    Student t = ds[j]; ds[j] = ds[j + 1]; ds[j + 1] = t;
                }
    }

    // Selection sort theo tên A-Z
    public void sapXepTheoTen() {
        for (int i = 0; i < count - 1; i++) {
            int min = i;
            for (int j = i + 1; j < count; j++)
                if (ds[j].getHoTen().compareToIgnoreCase(ds[min].getHoTen()) < 0)
                    min = j;
            Student t = ds[i]; ds[i] = ds[min]; ds[min] = t;
        }
    }

    public void thongKe() {
        int gioi = 0, kha = 0, tb = 0, yeu = 0;
        double tong = 0;
        Student max = ds[0], min = ds[0];

        for (int i = 0; i < count; i++) {
            tong += ds[i].getDiemTB();
            if (ds[i].getDiemTB() > max.getDiemTB()) max = ds[i];
            if (ds[i].getDiemTB() < min.getDiemTB()) min = ds[i];
            switch (ds[i].getXepLoai()) {
                case "Giỏi": gioi++; break;
                case "Khá": kha++; break;
                case "Trung bình": tb++; break;
                case "Yếu": yeu++; break;
            }
        }
        System.out.println("Giỏi: " + gioi + ", Khá: " + kha + ", TB: " + tb + ", Yếu: " + yeu);
        System.out.println("SV điểm cao nhất:"); max.hienThi();
        System.out.println("SV điểm thấp nhất:"); min.hienThi();
        System.out.printf("Điểm TB chung: %.2f%n", tong / count);
    }
}
