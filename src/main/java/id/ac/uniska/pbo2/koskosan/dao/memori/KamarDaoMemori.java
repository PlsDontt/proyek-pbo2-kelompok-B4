/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.koskosan.dao.memori;

import id.ac.uniska.pbo2.koskosan.dao.KamarDao;
import id.ac.uniska.pbo2.koskosan.model.Kamar;
import id.ac.uniska.pbo2.koskosan.model.StatusKamar;
import id.ac.uniska.pbo2.koskosan.model.TipeKamar;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 *
 * @author ACER
 */
public class KamarDaoMemori implements KamarDao {
    
    private final List<Kamar> daftar = new ArrayList<>();
    private int idTerakhir = 0;

    @Override
    public List<Kamar> semua() {
        List<Kamar> hasil = new ArrayList<>(daftar);
        hasil.sort(Comparator.comparing(Kamar::nomor));
        return hasil;
    }

    @Override
    public List<Kamar> cari(String kataKunci) {
        String kata = kataKunci == null ? "" : kataKunci.toLowerCase();
        List<Kamar> hasil = new ArrayList<>();
        for (Kamar kamar : daftar) {
            if (kamar.nomor().toLowerCase().contains(kata)
                    || kamar.tipe().label().toLowerCase().contains(kata)) {
                hasil.add(kamar);
            }
        }
        hasil.sort(Comparator.comparing(Kamar::nomor));
        return hasil;
    }
    
    @Override
    public Kamar cariId(int id) {
        for (Kamar kamar : daftar) {
            if (kamar.id() == id) {
                return kamar;
            }
        }
        return null;
    }
    
    @Override
    public Kamar cariNomor(String nomor) {
        for (Kamar kamar : daftar) {
            if (kamar.nomor().equalsIgnoreCase(nomor)) {
                return kamar;
            }
        }
        return null;
    }
    
    @Override
    public Kamar tambah(Kamar kamar) {
        idTerakhir++;
        Kamar salinan = kamar.denganId(idTerakhir);
        daftar.add(salinan);
        return salinan;
    }
    
    @Override
    public void ubah(Kamar kamar) {
        for (int i = 0; i < daftar.size(); i++) {
            if (daftar.get(i).id() == kamar.id()) {
                daftar.set(i, kamar);
                return;
            }
        }
    }
    
    @Override
    public void hapus(int id) {
        daftar.removeIf(kamar -> kamar.id() == id);
    }
    
    public static KamarDaoMemori denganContoh() {
        KamarDaoMemori dao = new KamarDaoMemori();
        dao.tambah(new Kamar(0, "101", TipeKamar.STANDAR, 500000, StatusKamar.KOSONG));
        dao.tambah(new Kamar(0, "102", TipeKamar.STANDAR, 500000, StatusKamar.TERISI));
        dao.tambah(new Kamar(0, "103", TipeKamar.AC, 800000, StatusKamar.KOSONG));
        dao.tambah(new Kamar(0, "201", TipeKamar.AC, 800000, StatusKamar.TERISI));
        dao.tambah(new Kamar(0, "202", TipeKamar.AC, 800000, StatusKamar.KOSONG));
        return dao;
    }
    
}
