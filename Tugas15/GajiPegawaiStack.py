"""
- Nama Program   : GajiPegawaiStack.py
- Nama & NPM     : Muhammad Yunus Habiby (140810250014)
                   Azrel Sakhi Reswara (140810250098)
                   Muhammad Kemal Firdaus (140810250101)
- Tanggal Dibuat : 13 Desember 2026
- Deskripsi      : Program menghitung total gaji harian dan lembur pegawai
                   menggunakan Stack berbasis Array dan Inheritance
"""

class Waktu:
    def __init__(self, jam=0, menit=0, detik=0):
        self.__jam = jam
        self.__menit = menit
        self.__detik = detik

    def set_jam(self, jam):
        self.__jam = jam

    def set_menit(self, menit):
        self.__menit = menit

    def set_detik(self, detik):
        self.__detik = detik

    def set_waktu(self, jam, menit, detik):
        self.__jam = jam
        self.__menit = menit
        self.__detik = detik

    def get_jam(self):
        return self.__jam

    def get_menit(self):
        return self.__menit

    def get_detik(self):
        return self.__detik

    @staticmethod
    def baca_angka_validasi(prompt, min_val, max_val):
        while True:
            teks = input(prompt).strip()
            try:
                nilai = int(teks)
                if min_val <= nilai <= max_val:
                    return nilai
                else:
                    print(f"  [!] Nilai tidak valid! Harus antara {min_val} sampai {max_val}.")
            except ValueError:
                print("  [!] Input harus berupa angka bulat, tidak boleh huruf atau simbol!")

    def input_waktu(self, jenis):
        print(f"Masukkan Waktu {jenis}:")
        self.__jam = self.baca_angka_validasi("  Jam (0-23)   : ", 0, 23)
        self.__menit = self.baca_angka_validasi("  Menit (0-59) : ", 0, 59)
        self.__detik = self.baca_angka_validasi("  Detik (0-59) : ", 0, 59)

    def hitung_selisih(self, akhir):
        awal_sec = self.__jam * 3600 + self.__menit * 60 + self.__detik
        akhir_sec = akhir.get_jam() * 3600 + akhir.get_menit() * 60 + akhir.get_detik()
        diff = akhir_sec - awal_sec

        if diff < 0:
            diff += 24 * 3600

        return Waktu(diff // 3600, (diff % 3600) // 60, diff % 60)

    def format_waktu(self):
        return f"{self.__jam:02d}:{self.__menit:02d}:{self.__detik:02d}"

    def format_lembur(self):
        return f"{self.__jam}:{self.__menit:02d}:{self.__detik:02d}"


class Person:
    def __init__(self, nama="", alamat=""):
        self._nama = nama
        self._alamat = alamat

    def get_nama(self):
        return self._nama

    def get_alamat(self):
        return self._alamat

    def set_nama(self, nama):
        self._nama = nama

    def set_alamat(self, alamat):
        self._alamat = alamat


class Pegawai(Person):
    def __init__(self, nip="", nama="", alamat="", gol=0, datang=None, pulang=None):
        super().__init__(nama, alamat)
        self.__nip = nip
        self.__gol = gol
        self.__datang = datang if datang is not None else Waktu()
        self.__pulang = pulang if pulang is not None else Waktu()

    def set_nip(self, nip):
        self.__nip = nip

    def set_gol(self, gol):
        self.__gol = gol

    def set_datang(self, datang):
        self.__datang = datang

    def set_pulang(self, pulang):
        self.__pulang = pulang

    def get_nip(self):
        return self.__nip

    def get_gol(self):
        return self.__gol

    def get_datang(self):
        return self.__datang

    def get_pulang(self):
        return self.__pulang

    def input_pegawai(self):
        self.__nip = input("Masukkan NIP          : ")
        self._nama = input("Masukkan Nama         : ")
        self._alamat = input("Masukkan Alamat       : ")
        self.__gol = Waktu.baca_angka_validasi("Masukkan Golongan(1-4): ", 1, 4)
        self.__datang.input_waktu("Datang")
        self.__pulang.input_waktu("Pulang")
        print("-" * 34)

    def get_lama_kerja(self):
        return self.__datang.hitung_selisih(self.__pulang)

    def get_lama_lembur(self):
        lama_kerja = self.get_lama_kerja()
        detik_kerja = lama_kerja.get_jam() * 3600 + lama_kerja.get_menit() * 60 + lama_kerja.get_detik()
        detik_8_jam = 8 * 3600

        if detik_kerja >= detik_8_jam:
            sisa_lembur = detik_kerja - detik_8_jam
            return Waktu(sisa_lembur // 3600, (sisa_lembur % 3600) // 60, sisa_lembur % 60)
        return Waktu(0, 0, 0)

    def get_gaji_harian(self):
        tarif = {1: 150000, 2: 200000, 3: 400000, 4: 500000}
        return tarif.get(self.__gol, 0)

    def get_biaya_lembur(self):
        tarif_lembur = {1: 50000, 2: 75000, 3: 150000, 4: 200000}
        return tarif_lembur.get(self.__gol, 0)

    def get_uang_lembur(self):
        return self.get_lama_lembur().get_jam() * self.get_biaya_lembur()

    def get_total_gaji(self):
        return self.get_gaji_harian() + self.get_uang_lembur()

    def get_status_peringatan(self):
        lama_kerja = self.get_lama_kerja()
        detik_kerja = lama_kerja.get_jam() * 3600 + lama_kerja.get_menit() * 60 + lama_kerja.get_detik()
        return "ok" if detik_kerja >= 8 * 3600 else "peringatan"

    @staticmethod
    def format_rupiah(angka):
        return f"{angka:,}".replace(",", ".")

    def cetak_row(self, no):
        print(
            f"| {no:<2d} | {self.__nip:<3s} | {self._nama:<10s} | {self._alamat:<10s} | {self.__gol:<3d} | "
            f"{self.__datang.format_waktu():<8s} | {self.__pulang.format_waktu():<8s} | "
            f"{self.get_lama_kerja().format_waktu():<8s} | {self.get_lama_lembur().format_lembur():<10s} | "
            f"{self.format_rupiah(self.get_gaji_harian()):>11s} | "
            f"{self.format_rupiah(self.get_uang_lembur()):>11s} | "
            f"{self.format_rupiah(self.get_total_gaji()):>11s} | "
            f"{self.get_status_peringatan():<10s} |"
        )


class Stack:
    def __init__(self, kapasitas):
        self.__data = [None] * kapasitas
        self.__kapasitas = kapasitas
        self.__top = -1

    def get_kapasitas(self):
        return self.__kapasitas

    def is_empty(self):
        return self.__top == -1

    def is_full(self):
        return self.__top == self.__kapasitas - 1

    def push(self, item):
        if self.is_full():
            raise OverflowError("Stack penuh")
        self.__top += 1
        self.__data[self.__top] = item

    def pop(self):
        if self.is_empty():
            raise IndexError("Stack kosong")
        item = self.__data[self.__top]
        self.__data[self.__top] = None
        self.__top -= 1
        return item


class StackPegawai(Stack):
    def __init__(self, kapasitas):
        super().__init__(kapasitas)

    def input_daftar_pegawai(self):
        urutan = 1
        while not self.is_full():
            print(f"\n--- Input Pegawai ke-{urutan} ---")
            p = Pegawai()
            p.input_pegawai()
            self.push(p)
            urutan += 1

    def hardcode_data(self):
        self.push(Pegawai("001", "Ali", "Dago 4", 3, Waktu(8, 30, 0), Waktu(16, 0, 0)))
        self.push(Pegawai("004", "Ida", "Uber 3", 2, Waktu(9, 0, 0), Waktu(21, 30, 0)))
        self.push(Pegawai("005", "Adi", "Riung 10", 1, Waktu(12, 40, 0), Waktu(23, 30, 0)))

    def rata_gaji(self):
        if self.is_empty():
            return 0

        temp = Stack(self.get_kapasitas())
        total = 0
        jumlah = 0

        while not self.is_empty():
            p = self.pop()
            total += p.get_total_gaji()
            jumlah += 1
            temp.push(p)

        while not temp.is_empty():
            self.push(temp.pop())

        return total // jumlah

    def gaji_tertinggi(self):
        if self.is_empty():
            return 0

        temp = Stack(self.get_kapasitas())
        tertinggi = None

        while not self.is_empty():
            p = self.pop()
            g = p.get_total_gaji()
            if tertinggi is None or g > tertinggi:
                tertinggi = g
            temp.push(p)

        while not temp.is_empty():
            self.push(temp.pop())

        return tertinggi

    def gaji_terendah(self):
        if self.is_empty():
            return 0

        temp = Stack(self.get_kapasitas())
        terendah = None

        while not self.is_empty():
            p = self.pop()
            g = p.get_total_gaji()
            if terendah is None or g < terendah:
                terendah = g
            temp.push(p)

        while not temp.is_empty():
            self.push(temp.pop())

        return terendah

    def cetak_laporan(self):
        rata = self.rata_gaji()
        tertinggi = self.gaji_tertinggi()
        terendah = self.gaji_terendah()

        print("\nDaftar Gaji Harian PT Informatika")
        garis = "+----+-----+------------+------------+-----+----------+----------+----------+------------+-------------+-------------+-------------+------------+"
        print(garis)
        print("| No | NIP | Nama       | Alamat     | Gol | Datang   | Pulang   | Lama     | Jam Lembur | Gaji Harian | Lembur      | Total       | Status     |")
        print(garis)

        no = 1
        while not self.is_empty():
            p = self.pop()
            p.cetak_row(no)
            no += 1
        print(garis)

        print(f"Rata-rata Gaji : Rp {Pegawai.format_rupiah(rata)}")
        print(f"Gaji Tertinggi : Rp {Pegawai.format_rupiah(tertinggi)}")
        print(f"Gaji Terendah  : Rp {Pegawai.format_rupiah(terendah)}")


class Menu:
    @staticmethod
    def tampilkan_pesan(pesan):
        print(pesan)

    def jalankan_menu(self):
        while True:
            print("\n=================================================")
            print("         PROGRAM GAJI HARIAN PT INFORMATIKA")
            print("=================================================")
            print("1. Input Data Pegawai")
            print("2. Gunakan Data Hardcode Pegawai")
            print("0. Keluar")

            pilihan = Waktu.baca_angka_validasi("Pilih menu : ", 0, 2)

            if pilihan == 1:
                stk_dinamis = StackPegawai(3)
                stk_dinamis.input_daftar_pegawai()
                stk_dinamis.cetak_laporan()
            elif pilihan == 2:
                stk_hardcode = StackPegawai(3)
                stk_hardcode.hardcode_data()
                stk_hardcode.cetak_laporan()
            elif pilihan == 0:
                self.tampilkan_pesan("\nProgram selesai. Terima kasih!")
                break
            else:
                self.tampilkan_pesan("Pilihan tidak valid, silakan coba lagi.")


if __name__ == "__main__":
    menu = Menu()
    menu.jalankan_menu()