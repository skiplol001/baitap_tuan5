package model;

import java.util.List;

public interface SinhVienDAO {

    public void insert(SinhVien sv);

    public void update(SinhVien sv);

    public void delete(int id);

    public SinhVien getById(int id);

    public List<SinhVien> getAll();
}
