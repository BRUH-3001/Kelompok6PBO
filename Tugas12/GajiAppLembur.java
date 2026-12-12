/*
 * Nama Program   : GajiAppLembur.java
 * Nama & NPM     : Muhammad Yunus Habiby (140810250014)
 *                  Azrel Sakhi Reswara (140810250098)
 *                  Muhammad Kemal Firdaus (140810250101)
 * Tanggal Dibuat : 24 November 2026
 * Deskripsi      : Program menghitung total gaji harian dan lembur pegawai
 *                  menggunakan Queue berbasis Array dan Inheritance
 */

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import java.util.Scanner;

class Waktu {
    private int jam;
    private int menit;
    private int detik;

    public Waktu() {
        this(0, 0, 0);
    }

    public Waktu(int jam, int menit, int detik) {
        this.jam = jam;
        this.menit = menit;
        this.detik = detik;
    }

    public void setJam(int jam) {
        this.jam = jam;
    }

    public void setMenit(int menit) {
        this.menit = menit;
    }

    public void setDetik(int detik) {
        this.detik = detik;
    }

    public void setWaktu(int jam, int menit, int detik) {
        this.jam = jam;
        this.menit = menit;
        this.detik = detik;
    }

    public int getJam() {
        return jam;
    }

    public int getMenit() {
        return menit;
    }

    public int getDetik() {
        return detik;
    }

    public static int bacaAngkaValidasi(Scanner scanner, String prompt, int minVal, int maxVal) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                int nilai = Integer.parseInt(input);
                if (nilai >= minVal && nilai <= maxVal) {
                    return nilai;
                } else {
                    System.out.printf("  [!] Nilai tidak valid! Harus antara %d sampai %d.%n", minVal, maxVal);
                }
            } catch (NumberFormatException e) {
                System.out.println("  [!] Input harus berupa angka bulat, tidak boleh huruf atau simbol!");
            }
        }
    }

    public void inputWaktu(Scanner scanner, String jenis) {
        System.out.println("Masukkan Waktu " + jenis + ":");
        this.jam = bacaAngkaValidasi(scanner, "  Jam (0-23)   : ", 0, 23);
        this.menit = bacaAngkaValidasi(scanner, "  Menit (0-59) : ", 0, 59);
        this.detik = bacaAngkaValidasi(scanner, "  Detik (0-59) : ", 0, 59);
    }

    public Waktu hitungSelisih(Waktu akhir) {
        int awalSec = this.jam * 3600 + this.menit * 60 + this.detik;
        int akhirSec = akhir.jam * 3600 + akhir.menit * 60 + akhir.detik;
        int diff = akhirSec - awalSec;

        if (diff < 0) {
            diff += 24 * 3600;
        }

        return new Waktu(diff / 3600, (diff % 3600) / 60, diff % 60);
    }

    public String formatWaktu() {
        return String.format("%02d:%02d:%02d", jam, menit, detik);
    }

    public String formatLembur() {
        return String.format("%d:%02d:%02d", jam, menit, detik);
    }
}

class Person {
    private String nama;
    private String alamat;

    public Person() {
        this("", "");
    }

    public Person(String nama, String alamat) {
        this.nama = nama;
        this.alamat = alamat;
    }

    public String getNama() {
        return nama;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }
}

class Pegawai extends Person {
    private String nip;
    private int gol;
    private Waktu datang;
    private Waktu pulang;
    private Waktu lamaKerja;
    private Waktu lamaLembur;
    private String statusPeringatan;
    private long gajiHarian;
    private long uangLembur;
    private long totalGaji;

    public Pegawai() {
        this("", "", "", 0, new Waktu(), new Waktu());
    }

    public Pegawai(String nip, String nama, String alamat, int gol, Waktu datang, Waktu pulang) {
        super(nama, alamat);
        this.nip = nip;
        this.gol = gol;
        this.datang = (datang != null) ? datang : new Waktu();
        this.pulang = (pulang != null) ? pulang : new Waktu();
        this.lamaKerja = new Waktu();
        this.lamaLembur = new Waktu();
        this.statusPeringatan = "";
    }

    public void inputPegawai(Scanner scanner) {
        System.out.print("Masukkan NIP          : ");
        this.nip = scanner.nextLine();
        System.out.print("Masukkan Nama         : ");
        setNama(scanner.nextLine());
        System.out.print("Masukkan Alamat       : ");
        setAlamat(scanner.nextLine());
        this.gol = Waktu.bacaAngkaValidasi(scanner, "Masukkan Golongan(1-4): ", 1, 4);
        this.datang.inputWaktu(scanner, "Datang");
        this.pulang.inputWaktu(scanner, "Pulang");
        System.out.println("-".repeat(34));
    }

    public void proses() {
        this.lamaKerja = this.datang.hitungSelisih(this.pulang);

        int detikKerja = this.lamaKerja.getJam() * 3600 + this.lamaKerja.getMenit() * 60 + this.lamaKerja.getDetik();
        int detik8Jam = 8 * 3600;

        if (detikKerja >= detik8Jam) {
            this.statusPeringatan = "ok";
            int sisaLembur = detikKerja - detik8Jam;
            this.lamaLembur = new Waktu(sisaLembur / 3600, (sisaLembur % 3600) / 60, sisaLembur % 60);
        } else {
            this.statusPeringatan = "peringatan";
            this.lamaLembur = new Waktu(0, 0, 0);
        }

        int jamLemburAktif = this.lamaLembur.getJam();

        switch (this.gol) {
            case 1:
                this.gajiHarian = 150000;
                this.uangLembur = jamLemburAktif * 50000L;
                break;
            case 2:
                this.gajiHarian = 200000;
                this.uangLembur = jamLemburAktif * 75000L;
                break;
            case 3:
                this.gajiHarian = 400000;
                this.uangLembur = jamLemburAktif * 150000L;
                break;
            case 4:
                this.gajiHarian = 500000;
                this.uangLembur = jamLemburAktif * 200000L;
                break;
            default:
                this.gajiHarian = 0;
                this.uangLembur = 0;
                break;
        }

        this.totalGaji = this.gajiHarian + this.uangLembur;
    }

    public String formatRupiah(long angka) {
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.GERMANY);
        symbols.setGroupingSeparator('.');
        DecimalFormat formatter = new DecimalFormat("#,##0", symbols);
        return formatter.format(angka);
    }

    public void cetakRow(int no) {
        System.out.printf("| %-2d | %-3s | %-10s | %-10s | %-3d | %-8s | %-8s | %-8s | %-10s | %11s | %11s | %11s | %-10s |%n",
                no,
                this.nip,
                getNama(),
                getAlamat(),
                this.gol,
                this.datang.formatWaktu(),
                this.pulang.formatWaktu(),
                this.lamaKerja.formatWaktu(),
                this.lamaLembur.formatLembur(),
                formatRupiah(this.gajiHarian),
                formatRupiah(this.uangLembur),
                formatRupiah(this.totalGaji),
                this.statusPeringatan);
    }
}

class Queue {
    private Pegawai[] data;
    private int depan;
    private int jumlah;

    public Queue(int kapasitas) {
        this.data = new Pegawai[kapasitas];
        this.depan = 0;
        this.jumlah = 0;
    }

    public boolean isEmpty() {
        return this.jumlah == 0;
    }

    public boolean isFull() {
        return this.jumlah == this.data.length;
    }

    public void enqueue(Pegawai item) {
        if (isFull()) {
            throw new IllegalStateException("Antrian penuh");
        }
        int belakang = (this.depan + this.jumlah) % this.data.length;
        this.data[belakang] = item;
        this.jumlah++;
    }

    public Pegawai dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Antrian kosong");
        }
        Pegawai item = this.data[this.depan];
        this.data[this.depan] = null;
        this.depan = (this.depan + 1) % this.data.length;
        this.jumlah--;
        return item;
    }
}

class QueuePegawai extends Queue {
    public QueuePegawai(int kapasitas) {
        super(kapasitas);
    }

    public void inputDaftarPegawai(Scanner scanner) {
        int urutan = 1;
        while (!isFull()) {
            System.out.printf("%n--- Input Pegawai ke-%d ---%n", urutan);
            Pegawai p = new Pegawai();
            p.inputPegawai(scanner);
            enqueue(p);
            urutan++;
        }
    }

    public void hardcodeData() {
        enqueue(new Pegawai("001", "Ali", "Dago 4", 3, new Waktu(8, 30, 0), new Waktu(16, 0, 0)));
        enqueue(new Pegawai("004", "Ida", "Uber 3", 2, new Waktu(9, 0, 0), new Waktu(21, 30, 0)));
        enqueue(new Pegawai("005", "Adi", "Riung 10", 1, new Waktu(12, 40, 0), new Waktu(23, 30, 0)));
    }

    public void cetakLaporan() {
        System.out.println("\nDaftar Gaji Harian PT Informatika");
        String garis = "+----+-----+------------+------------+-----+----------+----------+----------+------------+-------------+-------------+-------------+------------+";
        System.out.println(garis);
        System.out.println("| No | NIP | Nama       | Alamat     | Gol | Datang   | Pulang   | Lama     | Jam Lembur | Gaji Harian | Lembur      | Total       | Status     |");
        System.out.println(garis);

        int no = 1;
        while (!isEmpty()) {
            Pegawai p = dequeue();
            p.proses();
            p.cetakRow(no);
            no++;
        }
        System.out.println(garis);
    }
}

class Menu {
    private final Scanner scanner;

    public Menu(Scanner scanner) {
        this.scanner = scanner;
    }

    public static void tampilkanPesan(String pesan) {
        System.out.println(pesan);
    }

    public void jalankanMenu() {
        while (true) {
            System.out.println("\n=================================================");
            System.out.println("         PROGRAM GAJI HARIAN PT INFORMATIKA");
            System.out.println("=================================================");
            System.out.println("1. Input Data Pegawai");
            System.out.println("2. Gunakan Data Hardcode Pegawai");
            System.out.println("0. Keluar");

            int pilihan = Waktu.bacaAngkaValidasi(scanner, "Pilih menu : ", 0, 2);

            if (pilihan == 1) {
                QueuePegawai queDinamis = new QueuePegawai(3);
                queDinamis.inputDaftarPegawai(scanner);
                queDinamis.cetakLaporan();
            } else if (pilihan == 2) {
                QueuePegawai queHardcode = new QueuePegawai(3);
                queHardcode.hardcodeData();
                queHardcode.cetakLaporan();
            } else if (pilihan == 0) {
                tampilkanPesan("\nProgram selesai. Terima kasih!");
                break;
            } else {
                tampilkanPesan("Pilihan tidak valid, silakan coba lagi.");
            }
        }
    }
}

public class GajiAppLembur {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Menu menu = new Menu(scanner);
        menu.jalankanMenu();
        scanner.close();
    }
}