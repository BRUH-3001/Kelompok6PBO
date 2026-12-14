/*
Nama Program   : ArrayKendaraan.java
Nama & NPM     : Muhammad Yunus Habiby (140810250014)
                 Azrel Sakhi Reswara (140810250098)
                 Muhammad Kemal Firdaus (140810250101)
Tanggal Dibuat : 13 Desember 2026
Deskripsi      : Array of Object untuk menyimpan data kendaraan parkir beserta
                 ringkasan laporannya (jumlah, total, rata-rata, tertinggi, terendah).
*/

package com.mycompany.Model;

public class ArrayKendaraan {
    private final Kendaraan[] data;
    private int jumlah;

    public ArrayKendaraan(int kapasitas) {
        if (kapasitas < 1) {
            throw new IllegalArgumentException("Kapasitas minimal 1 kendaraan.");
        }
        this.data = new Kendaraan[kapasitas];
    }

    public void tambah(String jenis, String plat, Person pemilik, boolean areaDalam, Waktu masuk, Waktu keluar) {
        if (jumlah == data.length) {
            throw new IllegalStateException("Data penuh, kapasitas maksimal " + data.length + " kendaraan.");
        }
        // polimorfisme: variabel bertipe Kendaraan, objek bisa Mobil/Truk/Motor
        Kendaraan k;
        switch (jenis) {
            case "Mobil": k = new Mobil(plat, pemilik, areaDalam, masuk, keluar); break;
            case "Truk":  k = new Truk(plat, pemilik, areaDalam, masuk, keluar); break;
            case "Motor": k = new Motor(plat, pemilik, areaDalam, masuk, keluar); break;
            default: throw new IllegalArgumentException("Jenis kendaraan tidak dikenal: " + jenis);
        }
        data[jumlah++] = k;
    }

    public void HardcodeData() {
        tambah("Mobil", "D 1234 AB", new Person("Ali", "Dago 4"), false, new Waktu(8, 0, 0), new Waktu(17, 15, 10));
        tambah("Motor", "D 5678 CD", new Person("Ida", "Uber 3"), true, new Waktu(8, 0, 0), new Waktu(15, 30, 0));
        tambah("Truk", "D 9012 EF", new Person("Adi", "Riung 10"), false, new Waktu(7, 0, 0), new Waktu(10, 20, 0));
        tambah("Mobil", "B 4321 XY", new Person("Budi", "Dago 7"), true, new Waktu(9, 0, 0), new Waktu(11, 30, 0));
        tambah("Motor", "D 7788 GH", null, false, new Waktu(10, 0, 0), new Waktu(10, 30, 0));
        tambah("Truk", "F 1122 ZZ", null, false, new Waktu(6, 0, 0), new Waktu(12, 0, 0));
    }

    public int getJumlah() {
        return jumlah;
    }

    public Kendaraan get(int index) {
        if (index < 0 || index >= jumlah) {
            throw new IndexOutOfBoundsException("Index " + index + " di luar data (jumlah data " + jumlah + ").");
        }
        return data[index];
    }

    public int hitungJenis(String jenis) {
        int hasil = 0;
        for (int i = 0; i < jumlah; i++) {
            if (data[i].getJenis().equals(jenis)) {
                hasil++;
            }
        }
        return hasil;
    }

    public int getTotalBiaya() {
        int total = 0;
        for (int i = 0; i < jumlah; i++) {
            total += data[i].hitungBiaya();
        }
        return total;
    }

    public double getRataRataBiaya() {
        return (jumlah == 0) ? 0 : (double) getTotalBiaya() / jumlah;
    }

    public int getBiayaTertinggi() {
        if (jumlah == 0) {
            return 0;
        }
        int tertinggi = data[0].hitungBiaya();
        for (int i = 1; i < jumlah; i++) {
            tertinggi = Math.max(tertinggi, data[i].hitungBiaya());
        }
        return tertinggi;
    }

    public int getBiayaTerendah() {
        if (jumlah == 0) {
            return 0;
        }
        int terendah = data[0].hitungBiaya();
        for (int i = 1; i < jumlah; i++) {
            terendah = Math.min(terendah, data[i].hitungBiaya());
        }
        return terendah;
    }
}
