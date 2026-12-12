/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.koskosan.dao.jdbc;

/**
 *
 * @author LOQ
 */
import id.ac.uniska.pbo2.koskosan.config.Database;
import id.ac.uniska.pbo2.koskosan.dao.DataAksesException;
import id.ac.uniska.pbo2.koskosan.dao.PenghuniDao;
import id.ac.uniska.pbo2.koskosan.model.Penghuni;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PenghuniDaoJdbc implements PenghuniDao {

    private static final String SELECT =
            "SELECT id, nama, nomor_hp, asal, tanggal_masuk, kamar_id FROM penghuni";

    @Override
    public List<Penghuni> semua() {
        return query(SELECT + " ORDER BY nama");
    }

    @Override
    public List<Penghuni> cari(String kataKunci) {
        String pola = "%" + kataKunci + "%";

        return query(
                SELECT + " WHERE nama LIKE ? OR nomor_hp LIKE ? ORDER BY nama",
                pola, pola
        );
    }

    @Override
    public Penghuni cariId(int id) {
        List<Penghuni> hasil = query(SELECT + " WHERE id = ?", id);

        return hasil.isEmpty() ? null : hasil.get(0);
    }

    @Override
    public Penghuni tambah(Penghuni penghuni) {
        String sql = "INSERT INTO penghuni "
                + "(nama, nomor_hp, asal, tanggal_masuk, kamar_id) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            isiParameter(
                    ps,
                    penghuni.nama(),
                    penghuni.nomorHp(),
                    penghuni.asal(),
                    penghuni.tanggalMasuk(),
                    penghuni.kamarId()
            );

            ps.executeUpdate();

            try (ResultSet kunci = ps.getGeneratedKeys()) {
                if (kunci.next()) {
                    return penghuni.denganId(kunci.getInt(1));
                }

                throw new SQLException("ID penghuni gagal diperoleh.");
            }

        } catch (SQLException e) {
            throw new DataAksesException(
                    "Penghuni " + penghuni.nama() + " gagal disimpan.", e
            );
        }
    }

    @Override
    public void ubah(Penghuni penghuni) {
        String sql = "UPDATE penghuni SET nama = ?, nomor_hp = ?, "
                + "asal = ?, tanggal_masuk = ?, kamar_id = ? WHERE id = ?";

        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            isiParameter(
                    ps,
                    penghuni.nama(),
                    penghuni.nomorHp(),
                    penghuni.asal(),
                    penghuni.tanggalMasuk(),
                    penghuni.kamarId(),
                    penghuni.id()
            );

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new DataAksesException(
                    "Penghuni " + penghuni.nama() + " gagal diubah.", e
            );
        }
    }

    @Override
    public void hapus(int id) {
        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(
                     "DELETE FROM penghuni WHERE id = ?")) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLIntegrityConstraintViolationException e) {
            // Ditolak foreign key: penghuni masih tercatat di tabel pembayaran
            throw new DataAksesException(
                    "Penghuni tidak dapat dihapus karena masih memiliki riwayat pembayaran.", e
            );
        } catch (SQLException e) {
            throw new DataAksesException(
                    "Penghuni gagal dihapus.", e
            );
        }
    }

    /** Menjalankan SELECT dan mengubah hasilnya menjadi object Penghuni. */
    private List<Penghuni> query(String sql, Object... parameter) {
        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            isiParameter(ps, parameter);

            try (ResultSet rs = ps.executeQuery()) {
                List<Penghuni> hasil = new ArrayList<>();

                while (rs.next()) {
                    hasil.add(kePenghuni(rs));
                }

                return hasil;
            }

        } catch (SQLException e) {
            throw new DataAksesException(
                    "Data penghuni gagal dibaca.", e
            );
        }
    }

    /** Mengisi parameter SQL secara berurutan. */
    private static void isiParameter(
            PreparedStatement ps, Object... nilai) throws SQLException {

        for (int i = 0; i < nilai.length; i++) {
            Object value = nilai[i];

            if (value instanceof LocalDate tanggal) {
                ps.setDate(
                        i + 1,
                        java.sql.Date.valueOf(tanggal)
                );
            } else {
                ps.setObject(i + 1, value);
            }
        }
    }

    /** Mengubah satu baris ResultSet menjadi record Penghuni. */
    private static Penghuni kePenghuni(ResultSet rs) throws SQLException {
        int kamarId = rs.getInt("kamar_id");

        Integer kamarIdNullable = rs.wasNull() ? null : kamarId;

        LocalDate tanggalMasuk =
                rs.getDate("tanggal_masuk").toLocalDate();

        return new Penghuni(
                rs.getInt("id"),
                rs.getString("nama"),
                rs.getString("nomor_hp"),
                rs.getString("asal"),
                tanggalMasuk,
                kamarIdNullable
        );
    }
}
