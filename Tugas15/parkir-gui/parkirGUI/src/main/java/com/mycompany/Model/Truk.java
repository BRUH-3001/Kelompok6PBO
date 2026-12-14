/*
Nama Program   : Truk.java
Nama & NPM     : Muhammad Yunus Habiby (140810250014)
                 Azrel Sakhi Reswara (140810250098)
                 Muhammad Kemal Firdaus (140810250101)
Tanggal Dibuat : 13 Desember 2026
Deskripsi      : Class turunan Kendaraan untuk truk (hanya boleh parkir di luar gedung).
*/

package com.mycompany.Model;

public class Truk extends Kendaraan {
    public static final int TARIF_UMUM = 5000;

    public Truk(String plat, Person pemilik, boolean areaDalam, Waktu masuk, Waktu keluar) {
        super(plat, pemilik, areaDalam, masuk, keluar);
    }

    @Override
    public String getJenis() { return "Truk"; }

    @Override
    protected int getTarifUmum() { return TARIF_UMUM; }

    @Override
    protected boolean bolehAreaDalam() { return false; }
}
