/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package id.ac.uniska.pbo2.koskosan.controller;

import id.ac.uniska.pbo2.koskosan.dao.DataAksesException;
import id.ac.uniska.pbo2.koskosan.dao.KamarDao;
import id.ac.uniska.pbo2.koskosan.dao.PenghuniDao;
import id.ac.uniska.pbo2.koskosan.model.Kamar;
import id.ac.uniska.pbo2.koskosan.model.Penghuni;
import id.ac.uniska.pbo2.koskosan.model.StatusKamar;
import id.ac.uniska.pbo2.koskosan.view.PanelPenghuni;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PenghuniController {

    private final PenghuniDao dao;
    private final KamarDao kamarDao;
    private final PanelPenghuni view;

    public PenghuniController(
            PenghuniDao dao,
            KamarDao kamarDao,
            PanelPenghuni view) {

        this.dao = dao;
        this.kamarDao = kamarDao;
        this.view = view;

        view.getTambahButton().addActionListener(e -> jalankan(this::tambah));
        view.getUbahButton().addActionListener(e -> jalankan(this::ubah));
        view.getHapusButton().addActionListener(e -> jalankan(this::hapus));

        view.getCariButton().addActionListener(e -> jalankan(this::muatData));
        view.getCariField().addActionListener(e -> jalankan(this::muatData));

        jalankan(this::muatData);
    }

    private void jalankan(Runnable aksi) {
        try {
            aksi.run();
        } catch (DataAksesException e) {
            String detail = e.getCause() == null
                    ? ""
                    : "\n\nDetail: " + e.getCause().getMessage();

            view.tampilkanKesalahan(e.getMessage() + detail);
        }
    }

    public void muatData() {
        String kataKunci = view.getKataKunci();

        List<Penghuni> hasil;

        if (kataKunci.isEmpty()) {
            hasil = dao.semua();
        } else {
            hasil = dao.cari(kataKunci);
        }

        Map<Integer, String> nomorKamarMenurutId = new HashMap<>();

        for (Kamar kamar : kamarDao.semua()) {
            nomorKamarMenurutId.put(kamar.id(), kamar.nomor());
        }

        view.tampilkanData(hasil, nomorKamarMenurutId);

        if (!kataKunci.isEmpty() && hasil.isEmpty()) {
            view.tampilkanInfo(
                    "Penghuni tidak ditemukan. Periksa nama atau nomor HP, lalu coba lagi."
            );
        }
    }

    private void tambah() {
        Penghuni penghuni = view.tampilkanDialog("Tambah Penghuni", null);

        while (penghuni != null) {
            Penghuni duplikat = cariNomorHpTerdaftar(
                    penghuni.nomorHp(), 0
            );

            if (duplikat != null) {
                view.tampilkanKesalahan(
                        "Nomor HP " + penghuni.nomorHp()
                        + " sudah terdaftar atas nama " + duplikat.nama() + "."
                );

                penghuni = view.tampilkanDialog("Tambah Penghuni", penghuni);
                continue;
            }

            dao.tambah(penghuni);
            muatData();

            view.tampilkanInfo(
                    "Penghuni " + penghuni.nama() + " berhasil ditambahkan."
            );
            break;
        }
    }

    private void ubah() {
        Penghuni lama = view.getPenghuniTerpilih();

        if (lama == null) {
            return;
        }

        Penghuni baru = view.tampilkanDialog("Ubah Penghuni", lama);

        while (baru != null) {
            Penghuni duplikat = cariNomorHpTerdaftar(
                    baru.nomorHp(), lama.id()
            );

            if (duplikat != null) {
                view.tampilkanKesalahan(
                        "Nomor HP " + baru.nomorHp()
                        + " sudah terdaftar atas nama " + duplikat.nama() + "."
                );

                baru = view.tampilkanDialog("Ubah Penghuni", baru);
                continue;
            }

            dao.ubah(baru);
            muatData();

            view.tampilkanInfo(
                    "Data penghuni " + baru.nama() + " berhasil diubah."
            );
            break;
        }
    }

    private void hapus() {
        Penghuni penghuni = view.getPenghuniTerpilih();

        if (penghuni == null) {
            return;
        }

        boolean yakin = view.konfirmasi(
                "Hapus data penghuni " + penghuni.nama()
                + "? Data yang dihapus tidak dapat dikembalikan."
        );

        if (!yakin) {
            return;
        }

        dao.hapus(penghuni.id());

        if (penghuni.menempatiKamar()) {
            Kamar kamar = kamarDao.cariId(penghuni.kamarId());

            if (kamar != null) {
                kamarDao.ubah(
                        kamar.denganStatus(StatusKamar.KOSONG)
                );
            }
        }

        muatData();

        view.tampilkanInfo(
                "Data penghuni " + penghuni.nama() + " berhasil dihapus."
        );
    }

    private Penghuni cariNomorHpTerdaftar(
            String nomorHp, int idYangDiabaikan) {

        for (Penghuni penghuni : dao.cari(nomorHp)) {
            if (penghuni.nomorHp().equals(nomorHp)
                    && penghuni.id() != idYangDiabaikan) {
                return penghuni;
            }
        }

        return null;
    }
}
