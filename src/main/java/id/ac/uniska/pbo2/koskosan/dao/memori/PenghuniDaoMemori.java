/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.koskosan.dao.memori;

import id.ac.uniska.pbo2.koskosan.dao.PenghuniDao;
import id.ac.uniska.pbo2.koskosan.model.Penghuni;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 *
 * @author ACER
 */
public class PenghuniDaoMemori implements PenghuniDao {
    
    private final List<Penghuni> daftar = new ArrayList<>();
    private int idTerakhir = 0;

    @Override
    public List<Penghuni> semua() {
        List<Penghuni> hasil = new ArrayList<>(daftar);
        hasil.sort(Comparator.comparing(Penghuni::nama, String.CASE_INSENSITIVE_ORDER));
        return hasil;
    }

    @Override
    public List<Penghuni> cari(String kataKunci) {
        String kata = kataKunci == null ? "" : kataKunci.toLowerCase();
        List<Penghuni> hasil = new ArrayList<>();
        for (Penghuni penghuni : daftar) {
            if (penghuni.nama().toLowerCase().contains(kata)
                    || penghuni.nomorHp().contains(kata)) {
                hasil.add(penghuni);
            }
        }
        hasil.sort(Comparator.comparing(Penghuni::nama, String.CASE_INSENSITIVE_ORDER));
        return hasil;
    }

    @Override
    public Penghuni cariId(int id) {
        for (Penghuni penghuni : daftar) {
            if (penghuni.id() == id) {
                return penghuni;
            }
        }
        return null;
    }

    @Override
    public Penghuni tambah(Penghuni penghuni) {
        idTerakhir++;
        Penghuni salinan = penghuni.denganId(idTerakhir);
        daftar.add(salinan);
        return salinan;
    }

    @Override
    public void ubah(Penghuni penghuni) {
        for (int i = 0; i < daftar.size(); i++) {
            if (daftar.get(i).id() == penghuni.id()) {
                daftar.set(i, penghuni);
                return;
            }
        }
    }

    @Override
    public void hapus(int id) {
        daftar.removeIf(penghuni -> penghuni.id() == id);
    }

    public static PenghuniDaoMemori denganContoh() {
        PenghuniDaoMemori dao = new PenghuniDaoMemori();
        dao.tambah(new Penghuni(0, "Andi Pratama", "081234567801", "Banjarmasin", LocalDate.of(2026, 8, 1), 2));
        dao.tambah(new Penghuni(0, "Siti Rahma", "081234567802", "Martapura", LocalDate.of(2026, 9, 15), 4));
        dao.tambah(new Penghuni(0, "Budi Santoso", "081234567803", "Barabai", LocalDate.of(2026, 11, 1), null));
        return dao;
    }
    
}
