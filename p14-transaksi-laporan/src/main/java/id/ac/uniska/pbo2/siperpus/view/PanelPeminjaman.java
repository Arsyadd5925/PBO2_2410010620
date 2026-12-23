/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.siperpus.view;

import id.ac.uniska.pbo2.siperpus.model.Anggota;
import id.ac.uniska.pbo2.siperpus.model.BarisLaporan;
import id.ac.uniska.pbo2.siperpus.model.Buku;
import id.ac.uniska.pbo2.siperpus.util.Format;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.time.LocalDate;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;

/** Panel transaksi peminjaman dan pengembalian buku. */
public class PanelPeminjaman extends JPanel {

    private final BarisLaporanTableModel tabelModel = new BarisLaporanTableModel();

    private JComboBox<Anggota> anggotaCombo;
    private JComboBox<Buku> bukuCombo;
    private JTextField tanggalPinjamField;
    private JTextField tanggalKembaliField;
    private JButton pinjamButton;
    private JButton kembalikanButton;
    private JTable peminjamanTable;
    private JLabel infoLabel;

    public PanelPeminjaman() {
        initComponents();
        peminjamanTable.setDefaultRenderer(Long.class, new RupiahRenderer());
        tanggalPinjamField.putClientProperty("JTextField.placeholderText", "dd/mm/yyyy");
        tanggalKembaliField.putClientProperty("JTextField.placeholderText", "dd/mm/yyyy");
    }

    private void initComponents() {
        setLayout(new BorderLayout(0, 12));
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        // Panel form peminjaman di bagian atas
        JPanel formPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        anggotaCombo = new JComboBox<>();
        bukuCombo = new JComboBox<>();
        tanggalPinjamField = new JTextField(10);
        pinjamButton = new JButton("Pinjam");

        formPanel.add(new JLabel("Anggota:"));
        formPanel.add(anggotaCombo);
        formPanel.add(new JLabel("Buku:"));
        formPanel.add(bukuCombo);
        formPanel.add(new JLabel("Tgl Pinjam:"));
        formPanel.add(tanggalPinjamField);
        formPanel.add(pinjamButton);

        add(formPanel, BorderLayout.NORTH);

        // Tabel peminjaman aktif di bagian tengah
        peminjamanTable = new JTable(tabelModel);
        add(new JScrollPane(peminjamanTable), BorderLayout.CENTER);

        // Panel pengembalian & info di bagian bawah
        JPanel bawahPanel = new JPanel(new BorderLayout(8, 4));
        JPanel kembaliPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        tanggalKembaliField = new JTextField(10);
        kembalikanButton = new JButton("Kembalikan");

        kembaliPanel.add(new JLabel("Tgl Kembali:"));
        kembaliPanel.add(tanggalKembaliField);
        kembaliPanel.add(kembalikanButton);

        infoLabel = new JLabel("Pilih transaksi pada tabel lalu klik Kembalikan untuk memproses pengembalian.");
        bawahPanel.add(kembaliPanel, BorderLayout.WEST);
        bawahPanel.add(infoLabel, BorderLayout.SOUTH);

        add(bawahPanel, BorderLayout.SOUTH);
    }

    public void setTanggal(String tanggal) {
        tanggalPinjamField.setText(tanggal);
        tanggalKembaliField.setText(tanggal);
    }

    public void tampilkanPilihan(List<Anggota> daftarAnggota, List<Buku> daftarBuku) {
        anggotaCombo.setModel(new DefaultComboBoxModel<>(daftarAnggota.toArray(new Anggota[0])));
        bukuCombo.setModel(new DefaultComboBoxModel<>(daftarBuku.toArray(new Buku[0])));
    }

    public void tampilkanPeminjamanAktif(List<BarisLaporan> data, LocalDate acuan) {
        tabelModel.setData(data, acuan);
        infoLabel.setText("Total peminjaman aktif: " + data.size()
                + " | Acuan tanggal: " + Format.tanggal(acuan));
    }

    public Anggota getAnggotaTerpilih() {
        return (Anggota) anggotaCombo.getSelectedItem();
    }

    public Buku getBukuTerpilih() {
        return (Buku) bukuCombo.getSelectedItem();
    }

    public String getTanggalPinjam() {
        return tanggalPinjamField.getText().trim();
    }

    public String getTanggalKembali() {
        return tanggalKembaliField.getText().trim();
    }

    public BarisLaporan getPeminjamanTerpilih() {
        int baris = peminjamanTable.getSelectedRow();
        if (baris < 0) {
            return null;
        }
        return tabelModel.ambil(baris);
    }

    public JButton getPinjamButton() {
        return pinjamButton;
    }

    public JButton getKembalikanButton() {
        return kembalikanButton;
    }

    public boolean konfirmasi(String pesan) {
        int hasil = JOptionPane.showConfirmDialog(
                this, pesan, "Konfirmasi", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        return hasil == JOptionPane.YES_OPTION;
    }

    public void tampilkanInfo(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Informasi", JOptionPane.INFORMATION_MESSAGE);
    }

    public void tampilkanPeringatan(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Peringatan", JOptionPane.WARNING_MESSAGE);
    }

    public void tampilkanKesalahan(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Kesalahan", JOptionPane.ERROR_MESSAGE);
    }
}
