/*
- Nama Program   : GajiPegawaiStack.java
- Nama & NPM     : Muhammad Yunus Habiby (140810250014)
                   Azrel Sakhi Reswara (140810250098)
                   Muhammad Kemal Firdaus (140810250101)
- Tanggal Dibuat : 13 Desember 2026
- Deskripsi      : Program menghitung total gaji harian dan lembur pegawai
-                  menggunakan Stack berbasis Array dan Inheritance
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
    protected String nama = "";
    protected String alamat = "";

    public Person() {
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
    private String nip = "";
    private int gol = 0;
    private Waktu datang = new Waktu();
    private Waktu pulang = new Waktu();

    public Pegawai() {
    }

    public Pegawai(String nip, String nama, String alamat, int gol, Waktu datang, Waktu pulang) {
        super(nama, alamat);
        this.nip = nip;
        this.gol = gol;
        this.datang = datang;
        this.pulang = pulang;
    }

    public void setNip(String nip) {
        this.nip = nip;
    }

    public void setGol(int gol) {
        this.gol = gol;
    }

    public void setDatang(Waktu datang) {
        this.datang = datang;
    }

    public void setPulang(Waktu pulang) {
        this.pulang = pulang;
    }

    public String getNip() {
        return nip;
    }

    public int getGol() {
        return gol;
    }

    public Waktu getDatang() {
        return datang;
    }

    public Waktu getPulang() {
        return pulang;
    }

    public void inputPegawai(Scanner scanner) {
        System.out.print("Masukkan NIP          : ");
        this.nip = scanner.nextLine();
        System.out.print("Masukkan Nama         : ");
        this.nama = scanner.nextLine();
        System.out.print("Masukkan Alamat       : ");
        this.alamat = scanner.nextLine();
        this.gol = Waktu.bacaAngkaValidasi(scanner, "Masukkan Golongan(1-4): ", 1, 4);
        this.datang.inputWaktu(scanner, "Datang");
        this.pulang.inputWaktu(scanner, "Pulang");
        System.out.println("-".repeat(34));
    }

    public Waktu getLamaKerja() {
        return this.datang.hitungSelisih(this.pulang);
    }

    public Waktu getLamaLembur() {
        Waktu lamaKerja = getLamaKerja();
        int detikKerja = lamaKerja.getJam() * 3600 + lamaKerja.getMenit() * 60 + lamaKerja.getDetik();
        int detik8Jam = 8 * 3600;

        if (detikKerja >= detik8Jam) {
            int sisaLembur = detikKerja - detik8Jam;
            return new Waktu(sisaLembur / 3600, (sisaLembur % 3600) / 60, sisaLembur % 60);
        }
        return new Waktu(0, 0, 0);
    }

    public int getGajiHarian() {
        switch (this.gol) {
            case 1:
                return 150000;
            case 2:
                return 200000;
            case 3:
                return 400000;
            case 4:
                return 500000;
            default:
                return 0;
        }
    }

    public long getBiayaLembur() {
        switch (this.gol) {
            case 1:
                return 50000L;
            case 2:
                return 75000L;
            case 3:
                return 150000L;
            case 4:
                return 200000L;
            default:
                return 0L;
        }
    }

    public long getUangLembur() {
        return getLamaLembur().getJam() * getBiayaLembur();
    }

    public long getTotalGaji() {
        return getGajiHarian() + getUangLembur();
    }

    public String getStatusPeringatan() {
        Waktu lamaKerja = getLamaKerja();
        int detikKerja = lamaKerja.getJam() * 3600 + lamaKerja.getMenit() * 60 + lamaKerja.getDetik();
        return (detikKerja >= 8 * 3600) ? "ok" : "peringatan";
    }

    public static String formatRupiah(long angka) {
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.GERMANY);
        symbols.setGroupingSeparator('.');
        DecimalFormat formatter = new DecimalFormat("#,##0", symbols);
        return formatter.format(angka);
    }

    public void cetakRow(int no) {
        System.out.printf("| %-2d | %-3s | %-10s | %-10s | %-3d | %-8s | %-8s | %-8s | %-10s | %11s | %11s | %11s | %-10s |%n",
                no,
                this.nip,
                this.nama,
                this.alamat,
                this.gol,
                this.datang.formatWaktu(),
                this.pulang.formatWaktu(),
                getLamaKerja().formatWaktu(),
                getLamaLembur().formatLembur(),
                formatRupiah(getGajiHarian()),
                formatRupiah(getUangLembur()),
                formatRupiah(getTotalGaji()),
                getStatusPeringatan());
    }
}

class Stack {
    private Pegawai[] data;
    private int top;

    public Stack(int kapasitas) {
        this.data = new Pegawai[kapasitas];
        this.top = -1;
    }

    public int getKapasitas() {
        return this.data.length;
    }

    public boolean isEmpty() {
        return this.top == -1;
    }

    public boolean isFull() {
        return this.top == this.data.length - 1;
    }

    public void push(Pegawai item) {
        if (isFull()) {
            throw new IllegalStateException("Stack penuh");
        }
        this.top++;
        this.data[this.top] = item;
    }

    public Pegawai pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack kosong");
        }
        Pegawai item = this.data[this.top];
        this.data[this.top] = null;
        this.top--;
        return item;
    }
}

class StackPegawai extends Stack {
    public StackPegawai(int kapasitas) {
        super(kapasitas);
    }

    public void inputDaftarPegawai(Scanner scanner) {
        int urutan = 1;
        while (!isFull()) {
            System.out.printf("%n--- Input Pegawai ke-%d ---%n", urutan);
            Pegawai p = new Pegawai();
            p.inputPegawai(scanner);
            push(p);
            urutan++;
        }
    }

    public void hardcodeData() {
        push(new Pegawai("001", "Ali", "Dago 4", 3, new Waktu(8, 30, 0), new Waktu(16, 0, 0)));
        push(new Pegawai("004", "Ida", "Uber 3", 2, new Waktu(9, 0, 0), new Waktu(21, 30, 0)));
        push(new Pegawai("005", "Adi", "Riung 10", 1, new Waktu(12, 40, 0), new Waktu(23, 30, 0)));
    }

    public long rataGaji() {
        if (isEmpty()) return 0;

        Stack temp = new Stack(getKapasitas());
        long total = 0;
        int jumlah = 0;

        while (!isEmpty()) {
            Pegawai p = pop();
            total += p.getTotalGaji();
            jumlah++;
            temp.push(p);
        }

        while (!temp.isEmpty()) {
            push(temp.pop());
        }

        return total / jumlah;
    }

    public long gajiTertinggi() {
        if (isEmpty()) return 0;

        Stack temp = new Stack(getKapasitas());
        long tertinggi = Long.MIN_VALUE;

        while (!isEmpty()) {
            Pegawai p = pop();
            if (p.getTotalGaji() > tertinggi) {
                tertinggi = p.getTotalGaji();
            }
            temp.push(p);
        }

        while (!temp.isEmpty()) {
            push(temp.pop());
        }

        return tertinggi;
    }

    public long gajiTerendah() {
        if (isEmpty()) return 0;

        Stack temp = new Stack(getKapasitas());
        long terendah = Long.MAX_VALUE;

        while (!isEmpty()) {
            Pegawai p = pop();
            if (p.getTotalGaji() < terendah) {
                terendah = p.getTotalGaji();
            }
            temp.push(p);
        }

        while (!temp.isEmpty()) {
            push(temp.pop());
        }

        return terendah;
    }

    public void cetakLaporan() {
        long rata = rataGaji();
        long tertinggi = gajiTertinggi();
        long terendah = gajiTerendah();

        System.out.println("\nDaftar Gaji Harian PT Informatika");
        String garis = "+----+-----+------------+------------+-----+----------+----------+----------+------------+-------------+-------------+-------------+------------+";
        System.out.println(garis);
        System.out.println("| No | NIP | Nama       | Alamat     | Gol | Datang   | Pulang   | Lama     | Jam Lembur | Gaji Harian | Lembur      | Total       | Status     |");
        System.out.println(garis);

        int no = 1;
        while (!isEmpty()) {
            Pegawai p = pop();
            p.cetakRow(no);
            no++;
        }
        System.out.println(garis);

        System.out.println("Rata-rata Gaji : Rp " + Pegawai.formatRupiah(rata));
        System.out.println("Gaji Tertinggi : Rp " + Pegawai.formatRupiah(tertinggi));
        System.out.println("Gaji Terendah  : Rp " + Pegawai.formatRupiah(terendah));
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
                StackPegawai stkDinamis = new StackPegawai(3);
                stkDinamis.inputDaftarPegawai(scanner);
                stkDinamis.cetakLaporan();
            } else if (pilihan == 2) {
                StackPegawai stkHardcode = new StackPegawai(3);
                stkHardcode.hardcodeData();
                stkHardcode.cetakLaporan();
            } else if (pilihan == 0) {
                tampilkanPesan("\nProgram selesai. Terima kasih!");
                break;
            } else {
                tampilkanPesan("Pilihan tidak valid, silakan coba lagi.");
            }
        }
    }
}

public class GajiPegawaiStack {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Menu menu = new Menu(scanner);
        menu.jalankanMenu();
        scanner.close();
    }
}