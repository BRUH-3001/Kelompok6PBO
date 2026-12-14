/*
 * Nama Program   : GajiPegawaiStack.cpp
 * Nama & NPM     : Muhammad Yunus Habiby (140810250014)
                    Azrel Sakhi Reswara (140810250098)
                    Muhammad Kemal Firdaus (140810250101)
 * Tanggal Dibuat : 13 Desember 2026
 * Deskripsi      : Program menghitung total gaji harian dan lembur pegawai
                    menggunakan Stack berbasis Array statis dan Inheritance
 */

#include <iostream>
#include <string>
#include <iomanip>
#include <sstream>

using namespace std;

class Waktu {
private:
    int jam;
    int menit;
    int detik;

public:
    Waktu() {
        jam = 0;
        menit = 0;
        detik = 0;
    }

    Waktu(int j, int m, int d) {
        jam = j;
        menit = m;
        detik = d;
    }

    void setJam(int j) { 
        jam = j; 
    }

    void setMenit(int m) { 
        menit = m; 
    }

    void setDetik(int d) { 
        detik = d; 
    }

    void setWaktu(int j, int m, int d) {
        jam = j;
        menit = m;
        detik = d;
    }

    int getJam() { 
        return jam; 
    }

    int getMenit() { 
        return menit; 
    }

    int getDetik() { 
        return detik; 
    }

    static int bacaAngkaValidasi(string prompt, int minVal, int maxVal) {
        int nilai;
        while (true) {
            cout << prompt;
            if (cin >> nilai && nilai >= minVal && nilai <= maxVal) {
                cin.ignore(10000, '\n');
                return nilai;
            }
            cout << "  [!] Nilai tidak valid! Harus antara " << minVal << " sampai " << maxVal << ".\n";
            cin.clear();
            cin.ignore(10000, '\n');
        }
    }

    void inputWaktu(string jenis) {
        cout << "Masukkan Waktu " << jenis << ":\n";
        jam = bacaAngkaValidasi("  Jam (0-23)   : ", 0, 23);
        menit = bacaAngkaValidasi("  Menit (0-59) : ", 0, 59);
        detik = bacaAngkaValidasi("  Detik (0-59) : ", 0, 59);
    }

    Waktu hitungSelisih(Waktu akhir) {
        int awalSec = jam * 3600 + menit * 60 + detik;
        int akhirSec = akhir.jam * 3600 + akhir.menit * 60 + akhir.detik;
        int diff = akhirSec - awalSec;

        if (diff < 0) {
            diff += 24 * 3600;
        }

        return Waktu(diff / 3600, (diff % 3600) / 60, diff % 60);
    }

    string formatWaktu() {
        stringstream ss;
        ss << setfill('0') << setw(2) << jam << ":"
           << setw(2) << menit << ":"
           << setw(2) << detik;
        return ss.str();
    }

    string formatLembur() {
        stringstream ss;
        ss << jam << ":"
           << setfill('0') << setw(2) << menit << ":"
           << setw(2) << detik;
        return ss.str();
    }
};

class Person {
protected:
    string nama;
    string alamat;

public:
    Person() {
        nama = "";
        alamat = "";
    }

    Person(string n, string a) {
        nama = n;
        alamat = a;
    }

    string getNama() { 
        return nama; 
    }
    string getAlamat() { 
        return alamat; 
    }
    void setNama(string n) { 
        nama = n; 
    }
    void setAlamat(string a) { 
        alamat = a; 
    }
};

class Pegawai : public Person {
private:
    string nip;
    int gol;
    Waktu datang;
    Waktu pulang;

public:
    Pegawai() : Person() {
        nip = "";
        gol = 0;
    }

    Pegawai(string n, string nm, string al, int g, Waktu d, Waktu p)
        : Person(nm, al) {
        nip = n;
        gol = g;
        datang = d;
        pulang = p;
    }

    void setNip(string n) { 
        nip = n; 
    }

    void setGol(int g) { 
        gol = g; 
    }

    void setDatang(Waktu d) { 
        datang = d; 
    }

    void setPulang(Waktu p) { 
        pulang = p; 
    }

    string getNip() { 
        return nip; 
    }

    int getGol() { 
        return gol; 
    }

    Waktu getDatang() { 
        return datang; 
    }

    Waktu getPulang() { 
        return pulang; 
    }

    void inputPegawai() {
        cout << "Masukkan NIP          : ";
        getline(cin, nip);
        cout << "Masukkan Nama         : ";
        getline(cin, nama);
        cout << "Masukkan Alamat       : ";
        getline(cin, alamat);
        gol = Waktu::bacaAngkaValidasi("Masukkan Golongan(1-4): ", 1, 4);
        datang.inputWaktu("Datang");
        pulang.inputWaktu("Pulang");
        cout << "----------------------------------\n";
    }

    Waktu getLamaKerja() {
        return datang.hitungSelisih(pulang);
    }

    Waktu getLamaLembur() {
        Waktu lamaKerja = getLamaKerja();
        int detikKerja = lamaKerja.getJam() * 3600 + lamaKerja.getMenit() * 60 + lamaKerja.getDetik();
        int detik8Jam = 8 * 3600;

        if (detikKerja >= detik8Jam) {
            int sisaLembur = detikKerja - detik8Jam;
            return Waktu(sisaLembur / 3600, (sisaLembur % 3600) / 60, sisaLembur % 60);
        }
        return Waktu(0, 0, 0);
    }

    int getGajiHarian() {
        switch (gol) {
            case 1: return 150000;
            case 2: return 200000;
            case 3: return 400000;
            case 4: return 500000;
            default: return 0;
        }
    }

    long long getBiayaLembur() {
        switch (gol) {
            case 1: return 50000;
            case 2: return 75000;
            case 3: return 150000;
            case 4: return 200000;
            default: return 0;
        }
    }

    long long getUangLembur() {
        return getLamaLembur().getJam() * getBiayaLembur();
    }

    long long getTotalGaji() {
        return getGajiHarian() + getUangLembur();
    }

    string getStatusPeringatan() {
        Waktu lamaKerja = getLamaKerja();
        int detikKerja = lamaKerja.getJam() * 3600 + lamaKerja.getMenit() * 60 + lamaKerja.getDetik();
        return (detikKerja >= 8 * 3600) ? "ok" : "peringatan";
    }

    static string formatRupiah(long long angka) {
        string s = to_string(angka);
        int len = s.length() - 3;
        while (len > 0) {
            s.insert(len, ".");
            len -= 3;
        }
        return s;
    }

    void cetakRow(int no) {
        cout << "| " << left << setw(2) << no
             << " | " << setw(3) << nip
             << " | " << setw(10) << nama
             << " | " << setw(10) << alamat
             << " | " << setw(3) << gol
             << " | " << setw(8) << datang.formatWaktu()
             << " | " << setw(8) << pulang.formatWaktu()
             << " | " << setw(8) << getLamaKerja().formatWaktu()
             << " | " << setw(10) << getLamaLembur().formatLembur()
             << " | " << right << setw(11) << formatRupiah(getGajiHarian())
             << " | " << right << setw(11) << formatRupiah(getUangLembur())
             << " | " << right << setw(11) << formatRupiah(getTotalGaji())
             << " | " << left << setw(10) << getStatusPeringatan() << " |\n";
    }
};

class Stack {
private:
    Pegawai data[100];
    int top;
    int kapasitas;

public:
    Stack(int kap = 3) {
        kapasitas = kap;
        top = -1;
    }

    int getKapasitas() {
        return kapasitas;
    }

    bool isEmpty() {
        return top == -1;
    }

    bool isFull() {
        return top == kapasitas - 1;
    }

    void push(Pegawai item) {
        if (isFull()) {
            cout << "  [!] Stack penuh!\n";
            return;
        }
        top++;
        data[top] = item;
    }

    Pegawai pop() {
        if (isEmpty()) {
            cout << "  [!] Stack kosong!\n";
            return Pegawai();
        }
        Pegawai item = data[top];
        top--;
        return item;
    }
};

class StackPegawai : public Stack {
public:
    StackPegawai(int kapasitas = 3) : Stack(kapasitas) {}

    void inputDaftarPegawai() {
        int urutan = 1;
        while (!isFull()) {
            cout << "\n--- Input Pegawai ke-" << urutan << " ---\n";
            Pegawai p;
            p.inputPegawai();
            push(p);
            urutan++;
        }
    }

    void hardcodeData() {
        push(Pegawai("001", "Ali", "Dago 4", 3, Waktu(8, 30, 0), Waktu(16, 0, 0)));
        push(Pegawai("004", "Ida", "Uber 3", 2, Waktu(9, 0, 0), Waktu(21, 30, 0)));
        push(Pegawai("005", "Adi", "Riung 10", 1, Waktu(12, 40, 0), Waktu(23, 30, 0)));
    }

    long long rataGaji() {
        if (isEmpty()) return 0;

        Stack temp(getKapasitas());
        long long total = 0;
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

    long long gajiTertinggi() {
        if (isEmpty()) return 0;

        Stack temp(getKapasitas());
        long long tertinggi = -1;

        while (!isEmpty()) {
            Pegawai p = pop();
            if (tertinggi == -1 || p.getTotalGaji() > tertinggi) {
                tertinggi = p.getTotalGaji();
            }
            temp.push(p);
        }

        while (!temp.isEmpty()) {
            push(temp.pop());
        }

        return tertinggi;
    }

    long long gajiTerendah() {
        if (isEmpty()) return 0;

        Stack temp(getKapasitas());
        long long terendah = -1;

        while (!isEmpty()) {
            Pegawai p = pop();
            if (terendah == -1 || p.getTotalGaji() < terendah) {
                terendah = p.getTotalGaji();
            }
            temp.push(p);
        }

        while (!temp.isEmpty()) {
            push(temp.pop());
        }

        return terendah;
    }

    void cetakLaporan() {
        long long rata = rataGaji();
        long long tertinggi = gajiTertinggi();
        long long terendah = gajiTerendah();

        cout << "\nDaftar Gaji Harian PT Informatika\n";
        string garis = "+----+-----+------------+------------+-----+----------+----------+----------+------------+-------------+-------------+-------------+------------+";
        cout << garis << "\n";
        cout << "| No | NIP | Nama       | Alamat     | Gol | Datang   | Pulang   | Lama     | Jam Lembur | Gaji Harian | Lembur      | Total       | Status     |\n";
        cout << garis << "\n";

        int no = 1;
        while (!isEmpty()) {
            Pegawai p = pop();
            p.cetakRow(no);
            no++;
        }
        cout << garis << "\n";

        cout << "Rata-rata Gaji : Rp " << Pegawai::formatRupiah(rata) << "\n";
        cout << "Gaji Tertinggi : Rp " << Pegawai::formatRupiah(tertinggi) << "\n";
        cout << "Gaji Terendah  : Rp " << Pegawai::formatRupiah(terendah) << "\n";
    }
};

class Menu {
public:
    static void tampilkanPesan(string pesan) {
        cout << pesan << "\n";
    }

    void jalankanMenu() {
        while (true) {
            cout << "\n=================================================\n";
            cout << "         PROGRAM GAJI HARIAN PT INFORMATIKA\n";
            cout << "=================================================\n";
            cout << "1. Input Data Pegawai\n";
            cout << "2. Gunakan Data Hardcode Pegawai\n";
            cout << "0. Keluar\n";

            int pilihan = Waktu::bacaAngkaValidasi("Pilih menu : ", 0, 2);

            if (pilihan == 1) {
                StackPegawai stkDinamis(3);
                stkDinamis.inputDaftarPegawai();
                stkDinamis.cetakLaporan();
            } else if (pilihan == 2) {
                StackPegawai stkHardcode(3);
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
};

int main() {
    Menu menu;
    menu.jalankanMenu();
    return 0;
}