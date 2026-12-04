/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package id.ac.uniska.pbo2.koskosan.view;

import id.ac.uniska.pbo2.koskosan.model.Kamar;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import javax.swing.table.AbstractTableModel;

public class KamarTableModel extends AbstractTableModel {

    private static final String[] KOLOM = {
        "Nomor", "Tipe", "Tarif per Bulan", "Status"
    };

    private static final NumberFormat RUPIAH =
            NumberFormat.getIntegerInstance(Locale.of("id", "ID"));

    private List<Kamar> data = List.of();

    @Override
    public int getRowCount() {
        return data.size();
    }

    @Override
    public int getColumnCount() {
        return KOLOM.length;
    }

    @Override
    public String getColumnName(int kolom) {
        return KOLOM[kolom];
    }

    @Override
    public Class<?> getColumnClass(int kolom) {
        return String.class;
    }

    @Override
    public Object getValueAt(int baris, int kolom) {
        Kamar kamar = data.get(baris);

        return switch (kolom) {
            case 0 -> kamar.nomor();
            case 1 -> kamar.tipe().label();
            case 2 -> "Rp" + RUPIAH.format(kamar.tarifBulanan());
            case 3 -> kamar.status().label();
            default -> throw new IndexOutOfBoundsException(
                    "Kolom tidak dikenal: " + kolom
            );
        };
    }

    public void setData(List<Kamar> data) {
        this.data = List.copyOf(data);
        fireTableDataChanged();
    }

    public Kamar get(int baris) {
        return data.get(baris);
    }
}
