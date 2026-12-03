/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import model.ModelMahasiswa;
import view.MahasiswaView;

/**
 *
 * @author ibnuf
 */
public class MahasiswaController {
    private MahasiswaView view;

    // P3: Database masih berupa List di memori RAM
    private List<ModelMahasiswa> daftarMahasiswa;

    // Penampung nomor baris tabel yang sedang diklik user
    private int selectedRow = -1;

    public MahasiswaController(MahasiswaView view) {
        this.view = view;
        this.daftarMahasiswa = new ArrayList<>();

        initController();
    }

    private void initController() {
        // Daftarkan ketiga aksi tombol
        view.btnSimpan.addActionListener(e -> simpanMahasiswa());
        view.btnUbah.addActionListener(e -> ubahMahasiswa());
        view.btnHapus.addActionListener(e -> hapusMahasiswa());

        // Saat baris tabel diklik, naikkan datanya ke form input
        view.tblMahasiswa.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                selectedRow = view.tblMahasiswa.getSelectedRow();
                if (selectedRow != -1 && selectedRow < daftarMahasiswa.size()) {
                    ModelMahasiswa mhs = daftarMahasiswa.get(selectedRow);
                    view.txtNpm.setText(mhs.getNpm());
                    view.txtNama.setText(mhs.getNama());
                    view.txtKelas.setText(mhs.getKelas());
                }
            }
        });
    }

    // CREATE
    private void simpanMahasiswa() {
        String npm = view.txtNpm.getText().trim();
        String nama = view.txtNama.getText().trim();
        String kelas = view.txtKelas.getText().trim();

        if (npm.isEmpty() || nama.isEmpty() || kelas.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Semua data harus diisi!");
            return;
        }

        ModelMahasiswa mhs = new ModelMahasiswa(npm, nama, kelas);
        daftarMahasiswa.add(mhs);

        tampilkanData();
        bersihkanForm();
        JOptionPane.showMessageDialog(view, "Data berhasil disimpan di memori sementara!");
    }

    // READ
    private void tampilkanData() {
        view.tableModel.setRowCount(0);
        for (ModelMahasiswa mhs : daftarMahasiswa) {
            view.tableModel.addRow(new Object[]{
                mhs.getNpm(),
                mhs.getNama(),
                mhs.getKelas()
            });
        }
    }

    // UPDATE (Versi P3: Berdasarkan Index ArrayList)
    private void ubahMahasiswa() {
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(view, "Pilih baris pada tabel terlebih dahulu yang ingin diubah!");
            return;
        }

        String npm = view.txtNpm.getText().trim();
        String nama = view.txtNama.getText().trim();
        String kelas = view.txtKelas.getText().trim();

        if (npm.isEmpty() || nama.isEmpty() || kelas.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Semua data harus diisi!");
            return;
        }

        // Ambil objek lama di posisi terpilih, lalu perbarui isinya
        ModelMahasiswa mhs = daftarMahasiswa.get(selectedRow);
        mhs.setNpm(npm);
        mhs.setNama(nama);
        mhs.setKelas(kelas);

        tampilkanData();
        bersihkanForm();
        JOptionPane.showMessageDialog(view, "Data berhasil diperbarui di memori sementara!");
    }

    // DELETE
    private void hapusMahasiswa() {
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(view, "Pilih baris pada tabel yang ingin dihapus!");
            return;
        }

        daftarMahasiswa.remove(selectedRow);

        tampilkanData();
        bersihkanForm();
        JOptionPane.showMessageDialog(view, "Data berhasil dihapus!");
    }

    private void bersihkanForm() {
        selectedRow = -1;
        view.txtNpm.setText("");
        view.txtNama.setText("");
        view.txtKelas.setText("");
        view.tblMahasiswa.clearSelection();
    }
}
