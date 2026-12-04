/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package id.ac.uniska.pbo2.koskosan.dao;

import id.ac.uniska.pbo2.koskosan.model.Penghuni;
import java.util.List;

/**
 *
 * @author ACER
 */
public interface PenghuniDao {
    
    List<Penghuni> semua();

    List<Penghuni> cari(String kataKunci);

    Penghuni cariId(int id);

    Penghuni tambah(Penghuni penghuni);

    void ubah(Penghuni penghuni);

    void hapus(int id);
    
}
