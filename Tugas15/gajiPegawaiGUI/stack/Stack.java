package Tugas15.gajiPegawaiGUI.stack;

import Tugas15.gajiPegawaiGUI.model.Pegawai;

public class Stack {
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
            throw new IllegalStateException("Stack penuh! Maksimal " + getKapasitas() + " data.");
        }
        this.top++;
        this.data[this.top] = item;
    }

    public Pegawai pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack masih kosong!");
        }
        Pegawai item = this.data[this.top];
        this.data[this.top] = null;
        this.top--;
        return item;
    }
}
