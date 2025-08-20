package view;

import model.*;

public class Main {

    public static void main(String[] args) {
        SinhVienDAO dao = new SinhVienDAOImpl();
// Thêm sinh viên mới
        dao.insert(new SinhVien(0, "Lê Văn C", 22, "Nam"));
// Cập nhật
        dao.update(new SinhVien(1, "Nguyễn Văn A Updated", 23, "Nam"));
// Xóa
        dao.delete(2);
// Lấy 1 sinh viên
        System.out.println(dao.getById(1));
// Lấy tất cả sinh viên
        for (SinhVien sv : dao.getAll()) {
            System.out.println(sv);
        }
    }
}
