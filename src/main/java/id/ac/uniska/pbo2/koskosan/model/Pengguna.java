/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Record.java to edit this template
 */
package id.ac.uniska.pbo2.koskosan.model;

/**
 *
 * @author ACER
 */
public record Pengguna(int id, String username, String kataSandiHash, Peran peran) {
    
    public Pengguna denganId(int idBaru) {
        return new Pengguna(idBaru, username, kataSandiHash, peran);
    }

}
