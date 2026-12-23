/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.siperpus.view;

import java.awt.BorderLayout;
import javax.swing.JFrame;
import javax.swing.JTabbedPane;

/** Jendela utama aplikasi SiPerpus dengan navigasi tab. */
public class JendelaUtama extends JFrame {

    private final JTabbedPane tabbedPane;

    public JendelaUtama(PanelBuku panelBuku, PanelAnggota panelAnggota,
            PanelPeminjaman panelPeminjaman, PanelLaporan panelLaporan) {
        setTitle("SiPerpus - Sistem Informasi Perpustakaan");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(950, 620);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        tabbedPane = new JTabbedPane();
        tabbedPane.addTab("Buku", panelBuku);
        tabbedPane.addTab("Anggota", panelAnggota);
        tabbedPane.addTab("Peminjaman", panelPeminjaman);
        tabbedPane.addTab("Laporan", panelLaporan);

        add(tabbedPane, BorderLayout.CENTER);
    }

    public JTabbedPane getTabbedPane() {
        return tabbedPane;
    }
}
