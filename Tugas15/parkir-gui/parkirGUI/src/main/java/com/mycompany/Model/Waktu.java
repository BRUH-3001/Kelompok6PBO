/*
Nama Program   : Waktu.java
Nama & NPM     : Muhammad Yunus Habiby (140810250014)
                 Azrel Sakhi Reswara (140810250098)
                 Muhammad Kemal Firdaus (140810250101)
Tanggal Dibuat : 13 Desember 2026
Deskripsi      : Class waktu (jam, menit, detik) untuk modul parkir GUI.
*/

package com.mycompany.Model;

public class Waktu {
    private final int jam, menit, detik;

    public Waktu(int jam, int menit, int detik) {
        if (jam < 0 || jam > 23) {
            throw new IllegalArgumentException("Jam harus antara 0 sampai 23.");
        }
        if (menit < 0 || menit > 59) {
            throw new IllegalArgumentException("Menit harus antara 0 sampai 59.");
        }
        if (detik < 0 || detik > 59) {
            throw new IllegalArgumentException("Detik harus antara 0 sampai 59.");
        }
        this.jam = jam;
        this.menit = menit;
        this.detik = detik;
    }

    public int getTotalDetik() {
        return jam * 3600 + menit * 60 + detik;
    }

    // misal waktu akhir lebih kecil, dianggap hari berikutnya
    public Waktu hitungSelisih(Waktu akhir) {
        int selisih = akhir.getTotalDetik() - getTotalDetik();
        if (selisih < 0) {
            selisih += 24 * 3600;
        }
        return new Waktu(selisih / 3600, (selisih % 3600) / 60, selisih % 60);
    }

    public String formatWaktu() {
        return String.format("%02d:%02d:%02d", jam, menit, detik);
    }
}
