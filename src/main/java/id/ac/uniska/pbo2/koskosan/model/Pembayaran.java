/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Record.java to edit this template
 */
package id.ac.uniska.pbo2.koskosan.model;

import java.time.LocalDate;
import java.time.YearMonth;

/**
 *
 * @author ACER
 */
public record Pembayaran(int id, int penghuniId, int kamarId, YearMonth bulanTagihan, LocalDate tanggalBayar, int jumlah, StatusPembayaran status) {
    
    public Pembayaran denganId(int idBaru) {
        return new Pembayaran(idBaru, penghuniId, kamarId, bulanTagihan, tanggalBayar, jumlah, status);
    }

}
