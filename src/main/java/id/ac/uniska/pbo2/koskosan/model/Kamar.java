/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Record.java to edit this template
 */
package id.ac.uniska.pbo2.koskosan.model;

/**
 *
 * @author ACER
 */
public record Kamar(int id, String nomor, TipeKamar tipe, int tarifBulanan, StatusKamar status) {
    
    public Kamar denganId(int idBaru) {
        return new Kamar(idBaru, nomor, tipe, tarifBulanan, status);
    }

    public Kamar denganStatus(StatusKamar statusBaru) {
        return new Kamar(id, nomor, tipe, tarifBulanan, statusBaru);
    }

}
