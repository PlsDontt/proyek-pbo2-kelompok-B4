package id.ac.uniska.pbo2.koskosan.dao.jdbc;

import id.ac.uniska.pbo2.koskosan.config.Database;
import id.ac.uniska.pbo2.koskosan.dao.DataAksesException;
import id.ac.uniska.pbo2.koskosan.dao.KamarDao;
import id.ac.uniska.pbo2.koskosan.model.Kamar;
import id.ac.uniska.pbo2.koskosan.model.StatusKamar;
import id.ac.uniska.pbo2.koskosan.model.TipeKamar;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/** Implementasi KamarDao dengan MySQL. Seluruh SQL tabel kamar berada di kelas ini. */
public class KamarDaoJdbc implements KamarDao {

    private static final String SELECT = "SELECT id, nomor, tipe, tarif_bulanan, status FROM kamar";

    @Override
    public List<Kamar> semua() {
        return query(SELECT + " ORDER BY nomor");
    }

    @Override
    public List<Kamar> cari(String kataKunci) {
        String pola = "%" + kataKunci + "%";
        return query(SELECT + " WHERE nomor LIKE ? OR tipe LIKE ? ORDER BY nomor", pola, pola);
    }

    @Override
    public Kamar cariId(int id) {
        List<Kamar> hasil = query(SELECT + " WHERE id = ?", id);
        return hasil.isEmpty() ? null : hasil.get(0);
    }

    @Override
    public Kamar cariNomor(String nomor) {
        List<Kamar> hasil = query(SELECT + " WHERE nomor = ?", nomor);
        return hasil.isEmpty() ? null : hasil.get(0);
    }

    @Override
    public Kamar tambah(Kamar kamar) {
        String sql = "INSERT INTO kamar (nomor, tipe, tarif_bulanan, status) VALUES (?, ?, ?, ?)";
        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            isiParameter(ps, kamar.nomor(), kamar.tipe().name(), kamar.tarifBulanan(),
                    kamar.status().name());
            ps.executeUpdate();
            try (ResultSet kunci = ps.getGeneratedKeys()) {
                kunci.next();
                return kamar.denganId(kunci.getInt(1));
            }
        } catch (SQLException e) {
            throw new DataAksesException("Kamar " + kamar.nomor() + " gagal disimpan.", e);
        }
    }

    @Override
    public void ubah(Kamar kamar) {
        String sql = "UPDATE kamar SET nomor = ?, tipe = ?, tarif_bulanan = ?, status = ? "
                + "WHERE id = ?";
        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            isiParameter(ps, kamar.nomor(), kamar.tipe().name(), kamar.tarifBulanan(),
                    kamar.status().name(), kamar.id());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DataAksesException("Kamar " + kamar.nomor() + " gagal diubah.", e);
        }
    }

    @Override
    public void hapus(int id) {
        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement("DELETE FROM kamar WHERE id = ?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLIntegrityConstraintViolationException e) {
            // Ditolak foreign key: kamar masih dipakai tabel penghuni atau pembayaran
            throw new DataAksesException("Kamar tidak dapat dihapus karena masih tercatat "
                    + "pada data penghuni atau riwayat pembayaran.", e);
        } catch (SQLException e) {
            throw new DataAksesException("Kamar gagal dihapus.", e);
        }
    }

    /** Menjalankan SELECT dengan parameter lalu mengubah setiap baris menjadi object Kamar. */
    private List<Kamar> query(String sql, Object... parameter) {
        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            isiParameter(ps, parameter);
            try (ResultSet rs = ps.executeQuery()) {
                List<Kamar> hasil = new ArrayList<>();
                while (rs.next()) {
                    hasil.add(keKamar(rs));
                }
                return hasil;
            }
        } catch (SQLException e) {
            throw new DataAksesException("Data kamar gagal dibaca.", e);
        }
    }

    /** Mengisi tanda tanya pada SQL secara berurutan, dimulai dari nomor 1. */
    private static void isiParameter(PreparedStatement ps, Object... nilai) throws SQLException {
        for (int i = 0; i < nilai.length; i++) {
            ps.setObject(i + 1, nilai[i]);
        }
    }

    /** Kolom tipe dan status disimpan sebagai nama enum, misalnya 'AC' dan 'KOSONG'. */
    private static Kamar keKamar(ResultSet rs) throws SQLException {
        return new Kamar(rs.getInt("id"), rs.getString("nomor"),
                TipeKamar.valueOf(rs.getString("tipe")), rs.getInt("tarif_bulanan"),
                StatusKamar.valueOf(rs.getString("status")));
    }
}
