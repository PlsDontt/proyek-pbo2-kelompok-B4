package id.ac.uniska.pbo2.koskosan;

import com.formdev.flatlaf.FlatLightLaf;
import id.ac.uniska.pbo2.koskosan.controller.KamarController;
import id.ac.uniska.pbo2.koskosan.dao.KamarDao;
import id.ac.uniska.pbo2.koskosan.dao.memori.KamarDaoMemori;
import id.ac.uniska.pbo2.koskosan.view.JendelaKamar;
import javax.swing.SwingUtilities;

/** Titik awal aplikasi: merakit model, view, dan controller. */
public class AplikasiKos {

    public static void main(String[] args) {
        FlatLightLaf.setup();
        SwingUtilities.invokeLater(() -> {
            KamarDao dao = KamarDaoMemori.denganContoh();
            JendelaKamar jendela = new JendelaKamar("Pengelolaan Kos-kosan: Data Kamar");
            new KamarController(dao, jendela.getKamarPanel());
            jendela.setVisible(true);
        });
    }
}
