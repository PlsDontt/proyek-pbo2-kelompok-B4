/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package id.ac.uniska.pbo2.koskosan.model;

/**
 *
 * @author ACER
 */
public enum StatusPembayaran {
    
    TEPAT_WAKTU("Tepat Waktu"),
    TERLAMBAT("Terlambat");

    private final String label;

    StatusPembayaran(String label) {
        this.label = label;
    }

    public String label() {
        return label;
    }

    @Override
    public String toString() {
        return label;
    }
    
}
