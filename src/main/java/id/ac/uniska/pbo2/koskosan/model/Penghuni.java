/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Record.java to edit this template
 */
package id.ac.uniska.pbo2.koskosan.model;

import java.time.LocalDate;

/**
 *
 * @author ACER
 */
public record Penghuni(int id, String nama, String nomorHp, String asal, LocalDate tanggalMasuk, Integer kamarId) {
    
    public Penghuni denganId(int idBaru) {
        return new Penghuni(idBaru, nama, nomorHp, asal, tanggalMasuk, kamarId);
    }

    public Penghuni denganKamar(Integer kamarIdBaru) {
        return new Penghuni(id, nama, nomorHp, asal, tanggalMasuk, kamarIdBaru);
    }

    public boolean menempatiKamar() {
        return kamarId != null;
    }

}
