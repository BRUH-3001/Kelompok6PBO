/*
Nama Program   : Motor.java
Nama & NPM     : Muhammad Yunus Habiby (140810250014)
                 Azrel Sakhi Reswara (140810250098)
                 Muhammad Kemal Firdaus (140810250101)
Tanggal Dibuat : 13 Desember 2026
Deskripsi      : Class turunan Kendaraan untuk motor.
*/

package com.mycompany.Model;

public class Motor extends Kendaraan {
    public static final int TARIF_UMUM = 2000;

    public Motor(String plat, Person pemilik, boolean areaDalam, Waktu masuk, Waktu keluar) {
        super(plat, pemilik, areaDalam, masuk, keluar);
    }

    @Override
    public String getJenis() { return "Motor"; }

    @Override
    protected int getTarifUmum() { return TARIF_UMUM; }
}
