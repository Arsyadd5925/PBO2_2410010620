/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.siperpus;

import com.formdev.flatlaf.FlatLightLaf;
import id.ac.uniska.pbo2.siperpus.controller.AnggotaController;
import id.ac.uniska.pbo2.siperpus.controller.BukuController;
import id.ac.uniska.pbo2.siperpus.controller.LaporanController;
import id.ac.uniska.pbo2.siperpus.controller.PeminjamanController;
import id.ac.uniska.pbo2.siperpus.dao.AnggotaDao;
import id.ac.uniska.pbo2.siperpus.dao.BukuDao;
import id.ac.uniska.pbo2.siperpus.dao.LaporanDao;
import id.ac.uniska.pbo2.siperpus.dao.PeminjamanDao;
import id.ac.uniska.pbo2.siperpus.dao.jdbc.AnggotaDaoJdbc;
import id.ac.uniska.pbo2.siperpus.dao.jdbc.BukuDaoJdbc;
import id.ac.uniska.pbo2.siperpus.dao.jdbc.LaporanDaoJdbc;
import id.ac.uniska.pbo2.siperpus.dao.jdbc.PeminjamanDaoJdbc;
import id.ac.uniska.pbo2.siperpus.service.PeminjamanService;
import id.ac.uniska.pbo2.siperpus.view.JendelaUtama;
import id.ac.uniska.pbo2.siperpus.view.PanelAnggota;
import id.ac.uniska.pbo2.siperpus.view.PanelBuku;
import id.ac.uniska.pbo2.siperpus.view.PanelLaporan;
import id.ac.uniska.pbo2.siperpus.view.PanelPeminjaman;
import javax.swing.SwingUtilities;

/** Titik masuk utama aplikasi SiPerpus. */
public class AplikasiSiPerpus {

    public static void main(String[] args) {
        FlatLightLaf.setup();
        SwingUtilities.invokeLater(() -> {
            BukuDao bukuDao = new BukuDaoJdbc();
            AnggotaDao anggotaDao = new AnggotaDaoJdbc();
            PeminjamanDao peminjamanDao = new PeminjamanDaoJdbc();
            LaporanDao laporanDao = new LaporanDaoJdbc();
            PeminjamanService peminjamanService = new PeminjamanService(bukuDao, anggotaDao, peminjamanDao);

            PanelBuku panelBuku = new PanelBuku();
            PanelAnggota panelAnggota = new PanelAnggota();
            PanelPeminjaman panelPeminjaman = new PanelPeminjaman();
            PanelLaporan panelLaporan = new PanelLaporan();

            new BukuController(bukuDao, panelBuku);
            new AnggotaController(anggotaDao, panelAnggota);
            PeminjamanController peminjamanController = new PeminjamanController(
                    peminjamanService, anggotaDao, bukuDao, laporanDao, panelPeminjaman);
            LaporanController laporanController = new LaporanController(
                    laporanDao, panelLaporan);

            JendelaUtama jendela = new JendelaUtama(
                    panelBuku, panelAnggota, panelPeminjaman, panelLaporan);

            // Segarkan data otomatis saat berpindah tab
            jendela.getTabbedPane().addChangeListener(e -> {
                int index = jendela.getTabbedPane().getSelectedIndex();
                if (index == 2) {
                    peminjamanController.segarkan();
                } else if (index == 3) {
                    laporanController.segarkan();
                }
            });

            jendela.setVisible(true);
        });
    }
}
