/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package id.ac.uniska.pbo2.koskosan.dao;

import id.ac.uniska.pbo2.koskosan.model.Kamar;
import java.util.List;

/**
 *
 * @author ACER
 */
public interface KamarDao {
    
    List<Kamar> semua();

    List<Kamar> cari(String kataKunci);

    Kamar cariId(int id);

    Kamar cariNomor(String nomor);

    Kamar tambah(Kamar kamar);

    void ubah(Kamar kamar);

    void hapus(int id);
    
}
