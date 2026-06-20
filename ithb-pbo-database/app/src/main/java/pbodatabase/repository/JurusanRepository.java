package pbodatabase.repository;

import pbodatabase.models.Jurusan;
import pbodatabase.database.Database;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class JurusanRepository {

    // Method insert data ke db
    public boolean tambahJurusan(Jurusan jurusan) {
        // Kolom diubah menjadi "nama"
        String sql = "INSERT INTO jurusan (kode_jurusan, nama) VALUES (?, ?)";

        try (Connection conn = Database.connect();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            // Menggunakan getNama()
            stmt.setString(1, jurusan.getKodeJurusan());
            stmt.setString(2, jurusan.getNama());

            int rowsInserted = stmt.executeUpdate();
            return rowsInserted > 0;

        } catch (SQLException e) {
            System.out.println("Error tambah jurusan: " + e.getMessage());
            return false;
        }
    }

    // Method select data dari db
    public List<Jurusan> ambilSemuaJurusan() {
        List<Jurusan> listJurusan = new ArrayList<>();
        String sql = "SELECT * FROM jurusan";

        try (Connection conn = Database.connect();
                PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                // Hanya mengambil 2 parameter (kode_jurusan dan nama), tanpa ID angka
                Jurusan jur = new Jurusan(
                        rs.getString("kode_jurusan"),
                        rs.getString("nama"));
                listJurusan.add(jur);
            }

        } catch (SQLException e) {
            System.out.println("Error ambil jurusan : " + e.getMessage());
        }
        return listJurusan;
    }
}