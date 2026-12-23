/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.siperpus.controller;

import id.ac.uniska.pbo2.siperpus.dao.DataAksesException;
import id.ac.uniska.pbo2.siperpus.dao.LaporanDao;
import id.ac.uniska.pbo2.siperpus.model.BarisLaporan;
import id.ac.uniska.pbo2.siperpus.model.RekapBuku;
import id.ac.uniska.pbo2.siperpus.model.StatusPeminjaman;
import id.ac.uniska.pbo2.siperpus.util.Format;
import id.ac.uniska.pbo2.siperpus.view.PanelLaporan;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

/** Menangani penyaringan laporan peminjaman dan rekap per buku. */
public class LaporanController {

    private final LaporanDao laporanDao;
    private final PanelLaporan view;

    public LaporanController(LaporanDao laporanDao, PanelLaporan view) {
        this.laporanDao = laporanDao;
        this.view = view;
        LocalDate hariIni = LocalDate.now();
        view.setPeriode(Format.tanggal(hariIni.withDayOfMonth(1)), Format.tanggal(hariIni));
        view.getTampilkanButton().addActionListener(e -> jalankan(this::tampilkan));
    }

    public void segarkan() {
        jalankan(this::tampilkan);
    }

    private void jalankan(Runnable aksi) {
        try {
            aksi.run();
        } catch (DataAksesException e) {
            String detail = e.getCause() == null ? "" : "\n\nDetail: " + e.getCause().getMessage();
            view.tampilkanKesalahan(e.getMessage() + detail);
        }
    }

    private void tampilkan() {
        LocalDate dari = bacaTanggal(view.getTanggalDari(), "Tanggal dari");
        if (dari == null) {
            return;
        }
        LocalDate sampai = bacaTanggal(view.getTanggalSampai(), "Tanggal sampai");
        if (sampai == null) {
            return;
        }
        if (dari.isAfter(sampai)) {
            view.tampilkanPeringatan("Tanggal dari tidak boleh melewati tanggal sampai.");
            return;
        }
        StatusPeminjaman status = view.getStatusTerpilih();
        LocalDate acuan = LocalDate.now();
        List<BarisLaporan> rincian = laporanDao.peminjaman(dari, sampai, status, acuan);
        List<RekapBuku> rekap = laporanDao.rekapBuku(dari, sampai);
        long totalDenda = rincian.stream().mapToLong(BarisLaporan::denda).sum();
        view.tampilkanRincian(rincian, acuan, totalDenda);
        view.tampilkanRekap(rekap);
    }

    /** Mengembalikan null dan menampilkan peringatan jika format tanggal salah. */
    private LocalDate bacaTanggal(String teks, String namaIsian) {
        try {
            return Format.parseTanggal(teks);
        } catch (DateTimeParseException e) {
            view.tampilkanPeringatan(namaIsian + " harus berformat dd/mm/yyyy, contoh 01/12/2026.");
            return null;
        }
    }
}
