/*
Nama Program   : Kendaraan.java
Nama & NPM     : Muhammad Yunus Habiby (140810250014)
                 Azrel Sakhi Reswara (140810250098)
                 Muhammad Kemal Firdaus (140810250101)
Tanggal Dibuat : 13 Desember 2026
Deskripsi      : Class abstrak kendaraan parkir. Tarif dasar ditentukan class turunan
                 (Mobil, Truk, Motor), perhitungan biaya dilakukan di sini.
*/

package com.mycompany.Model;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;

public abstract class Kendaraan {
    public static final int TAMBAHAN_AREA_DALAM = 1000;

    private final String plat;
    private final Person pemilik;      // null = tanpa identitas
    private final boolean areaDalam;
    private final Waktu masuk;
    private final Waktu keluar;

    public Kendaraan(String plat, Person pemilik, boolean areaDalam, Waktu masuk, Waktu keluar) {
        if (plat == null || plat.trim().isEmpty()) {
            throw new IllegalArgumentException("Plat nomor tidak boleh kosong.");
        }
        this.plat = plat.trim();
        this.pemilik = pemilik;
        this.areaDalam = areaDalam;
        this.masuk = masuk;
        this.keluar = keluar;
    }

    public abstract String getJenis();
    protected abstract int getTarifUmum();

    protected boolean bolehAreaDalam() {
        return true;
    }

    private boolean isDalam() {
        return areaDalam && bolehAreaDalam();
    }

    public String getPlat() {
        return plat;
    }

    public Waktu getMasuk() {
        return masuk;
    }

    public Waktu getKeluar() {
        return keluar;
    }

    public String getArea() {
        return isDalam() ? "Dalam" : "Luar";
    }

    public String getPemilikTeks() {
        return (pemilik == null) ? "-" : pemilik.getNama() + " (" + pemilik.getAlamat() + ")";
    }

    public String getStatus() {
        return (pemilik == null) ? "Tanpa ID" : "Umum";
    }

    public Waktu getDurasi() {
        return masuk.hitungSelisih(keluar);
    }

    // dibulatkan ke atas per jam penuh, minimal 1 jam
    public int getJamTagihan() {
        int jam = (getDurasi().getTotalDetik() + 3599) / 3600;
        return (jam < 1) ? 1 : jam;
    }

    public int getTarifPerJam() {
        return getTarifUmum() + (isDalam() ? TAMBAHAN_AREA_DALAM : 0);
    }

    public int hitungBiaya() {
        return getJamTagihan() * getTarifPerJam();
    }

    public String getTarifTeks() {
        return formatRupiah(getTarifPerJam()) + "/jam";
    }

    public static String formatRupiah(double angka) {
        DecimalFormatSymbols simbol = new DecimalFormatSymbols();
        simbol.setGroupingSeparator('.');
        return new DecimalFormat("#,###", simbol).format(angka);
    }
}
