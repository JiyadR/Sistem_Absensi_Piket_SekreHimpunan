package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.LocalTime;

import com.toedter.calendar.JDateChooser;

import builder.PiketBuilder;
import dao.PiketDao;
import dao.PiketDaoImpl;
import model.Mahasiswa;
import model.Piket;
import table.PiketTableModel;

public class JFramePiket extends JFrame {

    private JDateChooser dateChooser;
    private JTextField txtNama, txtNim, txtDivisi, txtJamMulai, txtJamSelesai;
    private JButton btnSimpan, btnUpdate, btnDelete, btnReset;
    private JTable table;
    private PiketTableModel tableModel;
    private PiketDao piketDao;
    private int selectedId = -1;

    public JFramePiket() {
        setTitle("Aplikasi Absensi Piket Ruangan Sekre Himpunan");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        piketDao = new PiketDaoImpl();
        tableModel = new PiketTableModel(piketDao.getAll());

        initComponents();
        setVisible(true);
    }

    private void initComponents() {
        // Set layout to null for absolute positioning
        getContentPane().setLayout(null);

        // Panel for form inputs
        JPanel panelForm = new JPanel();
        panelForm.setLayout(null);
        panelForm.setBounds(20, 20, 860, 200);  // Set position and size of the form panel
        getContentPane().add(panelForm);

        JLabel lblTanggal = new JLabel("Tanggal Piket:");
        lblTanggal.setBounds(10, 10, 120, 30); // Set label position
        panelForm.add(lblTanggal);

        dateChooser = new JDateChooser();
        dateChooser.setDateFormatString("yyyy-MM-dd");
        dateChooser.setBounds(130, 10, 150, 30);  // Set date chooser position
        panelForm.add(dateChooser);

        JLabel lblNama = new JLabel("Nama:");
        lblNama.setBounds(10, 50, 120, 30);  // Set label position
        panelForm.add(lblNama);

        txtNama = new JTextField();
        txtNama.setBounds(130, 50, 200, 30);  // Set textfield position
        panelForm.add(txtNama);

        JLabel lblNim = new JLabel("NIM:");
        lblNim.setBounds(10, 90, 120, 30);  // Set label position
        panelForm.add(lblNim);

        txtNim = new JTextField();
        txtNim.setBounds(130, 90, 200, 30);  // Set textfield position
        panelForm.add(txtNim);

        JLabel lblDivisi = new JLabel("Divisi:");
        lblDivisi.setBounds(10, 130, 120, 30);  // Set label position
        panelForm.add(lblDivisi);

        txtDivisi = new JTextField();
        txtDivisi.setBounds(130, 130, 200, 30);  // Set textfield position
        panelForm.add(txtDivisi);

        JLabel lblJamMulai = new JLabel("Jam Mulai (HH:MM):");
        lblJamMulai.setBounds(10, 170, 120, 30);  // Set label position
        panelForm.add(lblJamMulai);

        txtJamMulai = new JTextField();
        txtJamMulai.setBounds(130, 170, 100, 30);  // Set textfield position
        panelForm.add(txtJamMulai);

        JLabel lblJamSelesai = new JLabel("Jam Selesai (HH:MM):");
        lblJamSelesai.setBounds(250, 170, 132, 30);  // Set label position
        panelForm.add(lblJamSelesai);

        txtJamSelesai = new JTextField();
        txtJamSelesai.setBounds(384, 170, 100, 30);  // Set textfield position
        panelForm.add(txtJamSelesai);

        // Panel for buttons
        JPanel panelTombol = new JPanel();
        panelTombol.setLayout(new FlowLayout());
        panelTombol.setBounds(20, 240, 860, 50); // Position for button panel
        getContentPane().add(panelTombol);

        btnSimpan = new JButton("Simpan");
        btnUpdate = new JButton("Update");
        btnDelete = new JButton("Delete");
        btnReset = new JButton("Reset");

        panelTombol.add(btnSimpan);
        panelTombol.add(btnUpdate);
        panelTombol.add(btnDelete);
        panelTombol.add(btnReset);

        // Panel for table (scrollable JTable)
        table = new JTable(tableModel);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(20, 300, 860, 250); // Set table position and size
        getContentPane().add(scroll);

        // Action listeners for buttons
        btnSimpan.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                simpanData();
            }
        });

        btnUpdate.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateData();
            }
        });

        btnDelete.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteData();
            }
        });

        btnReset.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                resetForm();
            }
        });

        table.getSelectionModel().addListSelectionListener(e -> isiFormDariTabel());
    }

    private void updateData() {
        if (selectedId == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data yang ingin diupdate!");
            return;
        }

        try {
            System.out.println("Updating data with ID: " + selectedId);

            LocalDate tanggal = dateChooser.getDate().toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDate();
            LocalTime mulai = LocalTime.parse(txtJamMulai.getText());
            LocalTime selesai = LocalTime.parse(txtJamSelesai.getText());

            Mahasiswa mhs = new Mahasiswa(txtNama.getText(), txtNim.getText(), txtDivisi.getText());

            Piket piket = new Piket(selectedId, tanggal, mulai, selesai, 
                    new service.AturanPiketDefault().hitungDurasi(mulai, selesai), 
                    new service.AturanPiketDefault().tentukanStatus(
                            new service.AturanPiketDefault().hitungDurasi(mulai, selesai)), 
                    mhs);

            piketDao.update(piket);
            tableModel.setList(piketDao.getAll());
            JOptionPane.showMessageDialog(this, "Data berhasil diupdate!");
            resetForm();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Input tidak valid: " + ex.getMessage());
        }
    }

    private void simpanData() {
        try {
            LocalDate tanggal = dateChooser.getDate().toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDate();
            LocalTime mulai = LocalTime.parse(txtJamMulai.getText());
            LocalTime selesai = LocalTime.parse(txtJamSelesai.getText());

            Mahasiswa mhs = new Mahasiswa(txtNama.getText(), txtNim.getText(), txtDivisi.getText());
            Piket piket = new PiketBuilder()
                    .setMahasiswa(mhs)
                    .setTanggal(tanggal)
                    .setJamMulai(mulai)
                    .setJamSelesai(selesai)
                    .build();

            piketDao.insert(piket);
            tableModel.setList(piketDao.getAll());
            JOptionPane.showMessageDialog(this, "Data berhasil disimpan!");
            resetForm();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Input tidak valid: " + ex.getMessage());
        }
    }

    private void deleteData() {
        if (selectedId == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data yang ingin dihapus!");
            return;
        }

        piketDao.delete(selectedId);
        tableModel.setList(piketDao.getAll());
        JOptionPane.showMessageDialog(this, "Data berhasil dihapus!");
        resetForm();
    }

    private void resetForm() {
        dateChooser.setDate(null);
        txtNama.setText("");
        txtNim.setText("");
        txtDivisi.setText("");
        txtJamMulai.setText("");
        txtJamSelesai.setText("");
        selectedId = -1;
    }

    private void isiFormDariTabel() {
        int row = table.getSelectedRow();
        if (row == -1) return;

        Piket p = tableModel.getPiketAt(row);
        selectedId = p.getId();
        dateChooser.setDate(java.sql.Date.valueOf(p.getTanggal()));
        txtNama.setText(p.getMahasiswa().getNama());
        txtNim.setText(p.getMahasiswa().getNim());
        txtDivisi.setText(p.getMahasiswa().getDivisi());
        txtJamMulai.setText(p.getJamMulai().toString());
        txtJamSelesai.setText(p.getJamSelesai().toString());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new JFramePiket();
            }
        });
    }
}
