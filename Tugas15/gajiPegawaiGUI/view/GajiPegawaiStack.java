package Tugas15.gajiPegawaiGUI.view;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import Tugas15.gajiPegawaiGUI.model.Pegawai;
import Tugas15.gajiPegawaiGUI.model.Waktu;
import Tugas15.gajiPegawaiGUI.stack.StackPegawai;

public class GajiPegawaiStack extends JFrame {
    private StackPegawai stackPegawai;

    private JTextField txtNip, txtNama, txtAlamat;
    private JComboBox<Integer> cmbGol;
    private JTextField txtJamDatang, txtMenitDatang, txtDetikDatang;
    private JTextField txtJamPulang, txtMenitPulang, txtDetikPulang;

    private DefaultTableModel tableModel;
    private JTable table;
    private JLabel lblRata, lblTertinggi, lblTerendah;

    public GajiPegawaiStack() {
        stackPegawai = new StackPegawai(10);

        setTitle("Program Gaji Harian PT Informatika (Stack LIFO)");
        setSize(1050, 620);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // --- Header ---
        JLabel lblJudul = new JLabel("DAFTAR GAJI HARIAN PT INFORMATIKA", SwingConstants.CENTER);
        lblJudul.setFont(new Font("SansSerif", Font.BOLD, 18));
        lblJudul.setBorder(BorderFactory.createEmptyBorder(10, 10, 5, 10));
        add(lblJudul, BorderLayout.NORTH);

        // --- Panel Form Input (Kiri) ---
        JPanel panelInput = new JPanel(new GridBagLayout());
        panelInput.setBorder(BorderFactory.createTitledBorder("Input Data Pegawai"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 6, 5, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        txtNip = new JTextField(12);
        txtNama = new JTextField(12);
        txtAlamat = new JTextField(12);
        cmbGol = new JComboBox<>(new Integer[]{1, 2, 3, 4});

        txtJamDatang = new JTextField(3);
        txtMenitDatang = new JTextField(3);
        txtDetikDatang = new JTextField(3);

        txtJamPulang = new JTextField(3);
        txtMenitPulang = new JTextField(3);
        txtDetikPulang = new JTextField(3);

        tambahField(panelInput, gbc, 0, "NIP :", txtNip);
        tambahField(panelInput, gbc, 1, "Nama :", txtNama);
        tambahField(panelInput, gbc, 2, "Alamat :", txtAlamat);
        tambahField(panelInput, gbc, 3, "Golongan :", cmbGol);

        JPanel panelDatang = new JPanel(new FlowLayout(FlowLayout.LEFT, 3, 0));
        panelDatang.add(txtJamDatang);
        panelDatang.add(new JLabel(":"));
        panelDatang.add(txtMenitDatang);
        panelDatang.add(new JLabel(":"));
        panelDatang.add(txtDetikDatang);
        tambahField(panelInput, gbc, 4, "Datang (J:M:D) :", panelDatang);

        JPanel panelPulang = new JPanel(new FlowLayout(FlowLayout.LEFT, 3, 0));
        panelPulang.add(txtJamPulang);
        panelPulang.add(new JLabel(":"));
        panelPulang.add(txtMenitPulang);
        panelPulang.add(new JLabel(":"));
        panelPulang.add(txtDetikPulang);
        tambahField(panelInput, gbc, 5, "Pulang (J:M:D) :", panelPulang);

        // Tombol Aksi
        JPanel panelTombol = new JPanel(new GridLayout(2, 2, 6, 6));
        JButton btnPush = new JButton("Push Data");
        JButton btnPop = new JButton("Pop Data");
        JButton btnHardcode = new JButton("Data Hardcode");
        JButton btnReset = new JButton("Reset Stack");

        panelTombol.add(btnPush);
        panelTombol.add(btnPop);
        panelTombol.add(btnHardcode);
        panelTombol.add(btnReset);

        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(15, 6, 5, 6);
        panelInput.add(panelTombol, gbc);

        add(panelInput, BorderLayout.WEST);

        // --- Panel Tabel (Tengah) ---
        String[] kolom = {
            "No", "NIP", "Nama", "Alamat", "Gol",
            "Datang", "Pulang", "Lama", "Jam Lembur",
            "Gaji Harian", "Lembur", "Total", "Status"
        };
        tableModel = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        table.setRowHeight(24);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Data Pegawai (Urutan Stack - LIFO)"));
        add(scrollPane, BorderLayout.CENTER);

        // --- Panel Ringkasan Statistik (Bawah) ---
        JPanel panelBawah = new JPanel(new GridLayout(3, 1, 4, 4));
        panelBawah.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createEmptyBorder(0, 10, 10, 10),
            BorderFactory.createTitledBorder("Ringkasan Gaji")
        ));

        lblRata = new JLabel("Rata-rata Gaji : Rp 0");
        lblTertinggi = new JLabel("Gaji Tertinggi : Rp 0");
        lblTerendah = new JLabel("Gaji Terendah  : Rp 0");

        Font fontStat = new Font("Monospaced", Font.BOLD, 13);
        lblRata.setFont(fontStat);
        lblTertinggi.setFont(fontStat);
        lblTerendah.setFont(fontStat);

        panelBawah.add(lblRata);
        panelBawah.add(lblTertinggi);
        panelBawah.add(lblTerendah);
        add(panelBawah, BorderLayout.SOUTH);

        // --- Event Listeners ---
        btnPush.addActionListener(e -> prosesPush());
        btnPop.addActionListener(e -> prosesPop());
        btnHardcode.addActionListener(e -> {
            stackPegawai.hardcodeData();
            refreshTampilan();
        });
        btnReset.addActionListener(e -> {
            while (!stackPegawai.isEmpty()) {
                stackPegawai.pop();
            }
            refreshTampilan();
        });
    }

    private void tambahField(JPanel panel, GridBagConstraints gbc, int row, String label, Component comp) {
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 1;
        panel.add(new JLabel(label), gbc);

        gbc.gridx = 1;
        panel.add(comp, gbc);
    }

    private void prosesPush() {
        try {
            if (stackPegawai.isFull()) {
                throw new Exception("Stack sudah penuh!");
            }

            String nip = txtNip.getText().trim();
            String nama = txtNama.getText().trim();
            String alamat = txtAlamat.getText().trim();

            if (nip.isEmpty() || nama.isEmpty() || alamat.isEmpty()) {
                throw new Exception("NIP, Nama, dan Alamat tidak boleh kosong!");
            }

            int gol = (Integer) cmbGol.getSelectedItem();

            int jD = Waktu.validasiAngka(txtJamDatang.getText(), "Jam Datang", 0, 23);
            int mD = Waktu.validasiAngka(txtMenitDatang.getText(), "Menit Datang", 0, 59);
            int dD = Waktu.validasiAngka(txtDetikDatang.getText(), "Detik Datang", 0, 59);

            int jP = Waktu.validasiAngka(txtJamPulang.getText(), "Jam Pulang", 0, 23);
            int mP = Waktu.validasiAngka(txtMenitPulang.getText(), "Menit Pulang", 0, 59);
            int dP = Waktu.validasiAngka(txtDetikPulang.getText(), "Detik Pulang", 0, 59);

            Pegawai p = new Pegawai(nip, nama, alamat, gol, new Waktu(jD, mD, dD), new Waktu(jP, mP, dP));
            stackPegawai.push(p);

            kosongkanForm();
            refreshTampilan();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Input Error", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void prosesPop() {
        try {
            Pegawai p = stackPegawai.pop();
            refreshTampilan();
            JOptionPane.showMessageDialog(this,
                "Data teratas di-Pop:\nNIP: " + p.getNip() + " - Nama: " + p.getNama(),
                "Info Pop Stack", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Stack Kosong", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void kosongkanForm() {
        txtNip.setText("");
        txtNama.setText("");
        txtAlamat.setText("");
        cmbGol.setSelectedIndex(0);
        txtJamDatang.setText("");
        txtMenitDatang.setText("");
        txtDetikDatang.setText("");
        txtJamPulang.setText("");
        txtMenitPulang.setText("");
        txtDetikPulang.setText("");
        txtNip.requestFocus();
    }

    private void refreshTampilan() {
        stackPegawai.tampilkanKeTabel(tableModel);
        lblRata.setText("Rata-rata Gaji : Rp " + Pegawai.formatRupiah(stackPegawai.rataGaji()));
        lblTertinggi.setText("Gaji Tertinggi : Rp " + Pegawai.formatRupiah(stackPegawai.gajiTertinggi()));
        lblTerendah.setText("Gaji Terendah  : Rp " + Pegawai.formatRupiah(stackPegawai.gajiTerendah()));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new GajiPegawaiStack().setVisible(true);
        });
    }
}
