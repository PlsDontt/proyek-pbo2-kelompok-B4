
package id.ac.uniska.pbo2.koskosan;

import com.formdev.flatlaf.FlatLightLaf;
import id.ac.uniska.pbo2.koskosan.controller.KamarController;
import id.ac.uniska.pbo2.koskosan.controller.PenghuniController;
import id.ac.uniska.pbo2.koskosan.dao.KamarDao;
import id.ac.uniska.pbo2.koskosan.dao.PenghuniDao;
import id.ac.uniska.pbo2.koskosan.dao.jdbc.KamarDaoJdbc;
import id.ac.uniska.pbo2.koskosan.dao.jdbc.PenghuniDaoJdbc;
import id.ac.uniska.pbo2.koskosan.view.JendelaUtama;
import javax.swing.SwingUtilities;

/** Titik awal aplikasi: merakit model, view, dan controller. */
public class AplikasiKos {

    public static void main(String[] args) {
        FlatLightLaf.setup();

        SwingUtilities.invokeLater(() -> {
            KamarDao kamarDao = new KamarDaoJdbc();
            PenghuniDao penghuniDao = new PenghuniDaoJdbc();

            JendelaUtama jendela = new JendelaUtama();
            jendela.setTitle("Pengelolaan Kos-kosan (MySQL)");
            jendela.setSize(900, 520);
            jendela.setLocationRelativeTo(null);

            new KamarController(
                    kamarDao,
                    jendela.getKamarPanel()
            );

            new PenghuniController(
                    penghuniDao,
                    kamarDao,
                    jendela.getPenghuniPanel()
            );

            jendela.setVisible(true);
        });
    }
}
