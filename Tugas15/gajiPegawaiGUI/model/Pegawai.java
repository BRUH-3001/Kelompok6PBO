package Tugas15.gajiPegawaiGUI.model;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

public class Pegawai extends Person {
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

    public Object[] toTableRow(int no) {
        return new Object[]{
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
            getStatusPeringatan()
        };
    }
}
