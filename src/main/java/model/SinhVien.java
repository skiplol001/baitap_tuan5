package model;

public class SinhVien {

    private int id;
    private String ten;
    private int tuoi;
    private String gioiTinh;
//Constructor

    public SinhVien() {
    }

    public SinhVien(int id, String ten, int tuoi, String gioiTinh) {
        this.id = id;
        this.ten = ten;
        this.tuoi = tuoi;
        this.gioiTinh = gioiTinh;
    }
// Getter & Setter

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public int getTuoi() {
        return tuoi;
    }

    public void setTuoi(int tuoi) {
        this.tuoi = tuoi;
    }

    public String getGioiTinh() {
        return gioiTinh;
    }

    public void setGioiTinh(String gioiTinh) {
        this.gioiTinh = gioiTinh;
    }

    @Override
    public String toString() {
        return id + " - " + ten + " - " + tuoi + " - " + gioiTinh;
    }
}
