/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.koskosan.view;

import id.ac.uniska.pbo2.koskosan.model.Penghuni;
import java.util.List;
import java.util.Map;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author ACER
 */
public class PenghuniTableModel extends AbstractTableModel {
    
    private static final String[] KOLOM = {
        "Nama", "Nomor HP", "Asal", "Tanggal Masuk", "Kamar"
    };

    private List<Penghuni> data = List.of();
    private Map<Integer, String> nomorKamarMenurutId = Map.of();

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
        Penghuni penghuni = data.get(baris);

        return switch (kolom) {
            case 0 -> penghuni.nama();
            case 1 -> penghuni.nomorHp();
            case 2 -> penghuni.asal();
            case 3 -> String.valueOf(penghuni.tanggalMasuk());
            case 4 -> nomorKamar(penghuni);
            default -> throw new IndexOutOfBoundsException(
                    "Kolom tidak dikenal: " + kolom
            );
        };
    }

    private String nomorKamar(Penghuni penghuni) {
        Integer kamarId = penghuni.kamarId();
        if (kamarId == null) {
            return "-";
        }
        return nomorKamarMenurutId.getOrDefault(kamarId, "-");
    }

    public void setData(List<Penghuni> data,
                        Map<Integer, String> nomorKamarMenurutId) {
        this.data = List.copyOf(data);
        this.nomorKamarMenurutId = Map.copyOf(nomorKamarMenurutId);
        fireTableDataChanged();
    }

    public Penghuni get(int baris) {
        return data.get(baris);
    }
    
}
