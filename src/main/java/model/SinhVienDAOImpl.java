package model;

import util.JDBCUtil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SinhVienDAOImpl implements SinhVienDAO {

    @Override
    public void insert(SinhVien sv) {
        String sql = "INSERT INTO SinhVien (ten, tuoi, gioiTinh) VALUES (?, ?, ?)";
        try (Connection conn = JDBCUtil.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, sv.getTen());
            ps.setInt(2, sv.getTuoi());

            ps.setString(3, sv.getGioiTinh());
            ps.executeUpdate();
        } catch (Exception e) {
        }
    }

    @Override
    public void update(SinhVien sv) {
        String sql = "UPDATE SinhVien SET ten=?, tuoi=?, gioiTinh=? WHERE id=?";
        try (Connection conn = JDBCUtil.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, sv.getTen());
            ps.setInt(2, sv.getTuoi());
            ps.setString(3, sv.getGioiTinh());
            ps.setInt(4, sv.getId());
            ps.executeUpdate();
        } catch (Exception e) {
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM SinhVien WHERE id=?";
        try (Connection conn = JDBCUtil.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
        }
    }

    @Override
    public SinhVien getById(int id) {

        SinhVien sv = null;
        String sql = "SELECT * FROM SinhVien WHERE id=?";
        try (Connection conn = JDBCUtil.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                sv = new SinhVien(
                        rs.getInt("id"),
                        rs.getString("ten"),
                        rs.getInt("tuoi"),
                        rs.getString("gioiTinh")
                );
            }
        } catch (Exception e) {
        }
        return sv;
    }

    @Override
    public List<SinhVien> getAll() {
        List<SinhVien> list = new ArrayList<>();
        String sql = "SELECT * FROM SinhVien";
        try (Connection conn = JDBCUtil.getConnection(); Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new SinhVien(
                        rs.getInt("id"),
                        rs.getString("ten"),
                        rs.getInt("tuoi"),
                        rs.getString("gioiTinh")
                ));
            }
        } catch (Exception e) {
        }
        return list;
    }
}
