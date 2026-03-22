package Sessoin11.Bai2.dao;

import Sessoin11.Bai2.context2.DBContext2;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class PharmacyDAO {

    // 1. Hiển thị danh sách thuốc
    public void getAllMedicines() {
        String sql = "SELECT medicine_name, stock FROM Pharmacy";

        try (Connection conn = DBContext2.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("=== DANH MỤC THUỐC ===");

            boolean hasData = false;

            while (rs.next()) {
                hasData = true;
                System.out.println(
                        "Thuốc: " + rs.getString("medicine_name") +
                                " | Tồn kho: " + rs.getInt("stock")
                );
            }

            if (!hasData) {
                System.out.println("Kho thuốc đang trống!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 2. Thêm thuốc
    public void addMedicine(String name, int stock) {
        String sql = "INSERT INTO Pharmacy(medicine_name, stock) VALUES (?, ?)";

        try (Connection conn = DBContext2.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setInt(2, stock);
            ps.executeUpdate();

            System.out.println("✔ Thêm thuốc thành công!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 3. Cập nhật tồn kho
    public void updateStock(String name, int stock) {
        String sql = "UPDATE Pharmacy SET stock = ? WHERE medicine_name = ?";

        try (Connection conn = DBContext2.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, stock);
            ps.setString(2, name);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("✔Cập nhật thành công!");
            } else {
                System.out.println(" Không tìm thấy thuốc!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 4. Xóa thuốc
    public void deleteMedicine(String name) {
        String sql = "DELETE FROM Pharmacy WHERE medicine_name = ?";

        try (Connection conn = DBContext2.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, name);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Xóa thành công!");
            } else {
                System.out.println("Không tìm thấy thuốc!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}