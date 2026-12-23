/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.siperpus.model;

/** Satu baris rekap jumlah peminjaman dan total denda per buku. */
public record RekapBuku(String kode, String judul, int jumlah, long totalDenda) {
}
