/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package id.ac.uniska.pbo2.koskosan.controller;

import id.ac.uniska.pbo2.koskosan.dao.DataAksesException;
import id.ac.uniska.pbo2.koskosan.dao.KamarDao;
import id.ac.uniska.pbo2.koskosan.model.Kamar;
import id.ac.uniska.pbo2.koskosan.model.StatusKamar;
import id.ac.uniska.pbo2.koskosan.view.PanelKamar;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

public class KamarController {

    private final KamarDao dao;
    private final PanelKamar view;

    public KamarController(KamarDao dao, PanelKamar view) {
        this.dao = dao;
        this.view = view;

        view.getTambahButton().addActionListener(e -> jalankan(this::tambah));
        view.getUbahButton().addActionListener(e -> jalankan(this::ubah));
        view.getHapusButton().addActionListener(e -> jalankan(this::hapus));

        view.getCariButton().addActionListener(e -> jalankan(this::muatData));
        view.getCariField().addActionListener(e -> jalankan(this::muatData));

        // Muat ulang setiap kali tab Data Kamar dibuka, karena status kamar
        // dapat berubah dari tab Data Penghuni (misalnya penghuni dihapus)
        view.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                jalankan(KamarController.this::muatData);
            }
        });

        jalankan(this::muatData);
    }

    /** Menjalankan aksi dan mengubah kegagalan database menjadi pesan untuk pengguna. */
    private void jalankan(Runnable aksi) {
        try {
            aksi.run();
        } catch (DataAksesException e) {
            String detail = e.getCause() == null ? "" : "\n\nDetail: " + e.getCause().getMessage();
            view.tampilkanKesalahan(e.getMessage() + detail);
        }
    }

    public void muatData() {
        String kataKunci = view.getKataKunci();

        if (kataKunci.isEmpty()) {
            view.tampilkanData(dao.semua());
        } else {
            var hasil = dao.cari(kataKunci);
            view.tampilkanData(hasil);

            if (hasil.isEmpty()) {
                view.tampilkanInfo(
                    "Kamar tidak ditemukan. Periksa nomor atau tipe yang dicari, lalu coba lagi."
                );
            }
        }
    }

    private void tambah() {
        Kamar kamar = view.tampilkanDialog("Tambah Kamar", null);

        while (kamar != null) {
            Kamar duplikat = dao.cariNomor(kamar.nomor());

            if (duplikat != null) {
                view.tampilkanKesalahan(
                    "Nomor kamar " + kamar.nomor()
                    + " sudah ada. Gunakan nomor kamar yang lain."
                );

                kamar = view.tampilkanDialog("Tambah Kamar", kamar);
                continue;
            }

            dao.tambah(kamar);
            muatData();

            view.tampilkanInfo(
                "Kamar " + kamar.nomor() + " berhasil ditambahkan"
            );
            break;
        }
    }

    private void ubah() {
        Kamar lama = view.getKamarTerpilih();

        if (lama == null) {
            return;
        }

        Kamar baru = view.tampilkanDialog("Ubah Kamar", lama);

        while (baru != null) {
            Kamar duplikat = dao.cariNomor(baru.nomor());

            if (duplikat != null && duplikat.id() != lama.id()) {
                view.tampilkanKesalahan(
                    "Nomor kamar " + baru.nomor()
                    + " sudah ada. Gunakan nomor kamar yang lain."
                );

                baru = view.tampilkanDialog("Ubah Kamar", baru);
                continue;
            }

            dao.ubah(baru);
            muatData();

            view.tampilkanInfo(
                "Kamar " + baru.nomor() + " berhasil diubah"
            );
            break;
        }
    }

    private void hapus() {
        Kamar kamar = view.getKamarTerpilih();

        if (kamar == null) {
            return;
        }

        boolean yakin = view.konfirmasi(
            "Hapus kamar " + kamar.nomor()
            + "? Data yang dihapus tidak dapat dikembalikan."
        );

        if (!yakin) {
            return;
        }

        if (kamar.status() != StatusKamar.KOSONG) {
            view.tampilkanKesalahan(
                "Kamar " + kamar.nomor()
                + " sedang ditempati. Hapus data penghuninya lebih dulu "
                + "(kamar otomatis kembali Kosong), lalu hapus kamar ini."
            );
            return;
        }

        dao.hapus(kamar.id());
        muatData();

        view.tampilkanInfo(
            "Kamar " + kamar.nomor() + " berhasil dihapus"
        );
    }
}