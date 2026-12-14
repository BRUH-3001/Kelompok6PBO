package Tugas15.gajiPegawaiGUI.stack;

import Tugas15.gajiPegawaiGUI.model.Pegawai;
import javax.swing.table.DefaultTableModel;
import Tugas15.gajiPegawaiGUI.model.Waktu;

public class StackPegawai extends Stack {
    public StackPegawai(int kapasitas) {
        super(kapasitas);
    }

    public void hardcodeData() {
        while (!isEmpty()) {
            pop();
        }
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

    public void tampilkanKeTabel(DefaultTableModel model) {
        model.setRowCount(0);
        Stack temp = new Stack(getKapasitas());
        int no = 1;

        while (!isEmpty()) {
            Pegawai p = pop();
            model.addRow(p.toTableRow(no));
            temp.push(p);
            no++;
        }

        while (!temp.isEmpty()) {
            push(temp.pop());
        }
    }
}