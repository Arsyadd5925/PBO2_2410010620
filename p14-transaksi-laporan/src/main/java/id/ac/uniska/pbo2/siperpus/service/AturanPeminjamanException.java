/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.siperpus.service;

/**
 * Permintaan yang melanggar aturan perpustakaan, misalnya stok habis.
 */
public class AturanPeminjamanException extends Exception {
    public AturanPeminjamanException(String pesan) {
        super(pesan);
    }
}
