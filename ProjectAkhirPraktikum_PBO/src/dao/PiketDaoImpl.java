package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Time;
import java.sql.Date;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import model.Mahasiswa;
import model.Piket;
import config.DatabaseConnection;

public class PiketDaoImpl implements PiketDao {
    private Connection conn;

    public PiketDaoImpl() {
        conn = DatabaseConnection.getConnection();
    }

    @Override
    public void insert(Piket piket) {
        String sql = "INSERT INTO piket_harian (tanggal, nama, nim, divisi, jam_mulai, jam_selesai, durasi, status) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try {
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setDate(1, Date.valueOf(piket.getTanggal()));
            ps.setString(2, piket.getMahasiswa().getNama());
            ps.setString(3, piket.getMahasiswa().getNim());
            ps.setString(4, piket.getMahasiswa().getDivisi());
            ps.setTime(5, Time.valueOf(piket.getJamMulai()));
            ps.setTime(6, Time.valueOf(piket.getJamSelesai()));
            ps.setInt(7, piket.getDurasi());
            ps.setString(8, piket.getStatus());

            ps.executeUpdate();
            System.out.println("Insert berhasil!");

        } catch (SQLException e) {
            System.out.println("Insert gagal: " + e.getMessage());
        }
    }

    @Override
    public void update(Piket piket) {
        String sql = "UPDATE piket_harian SET tanggal=?, nama=?, nim=?, divisi=?, "
                   + "jam_mulai=?, jam_selesai=?, durasi=?, status=? WHERE id=?";

        try {
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setDate(1, Date.valueOf(piket.getTanggal()));
            ps.setString(2, piket.getMahasiswa().getNama());
            ps.setString(3, piket.getMahasiswa().getNim());
            ps.setString(4, piket.getMahasiswa().getDivisi());
            ps.setTime(5, Time.valueOf(piket.getJamMulai()));
            ps.setTime(6, Time.valueOf(piket.getJamSelesai()));
            ps.setInt(7, piket.getDurasi());
            ps.setString(8, piket.getStatus());
            ps.setInt(9, piket.getId());  // Pastikan ID dimasukkan untuk update

            ps.executeUpdate();
            System.out.println("Update berhasil!");

        } catch (SQLException e) {
            System.out.println("Update gagal: " + e.getMessage());
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM piket_harian WHERE id=?";

        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);

            ps.executeUpdate();
            System.out.println("Delete berhasil!");

        } catch (SQLException e) {
            System.out.println("Delete gagal: " + e.getMessage());
        }
    }

    @Override
    public List<Piket> getAll() {
        List<Piket> list = new ArrayList<>();

        String sql = "SELECT * FROM piket_harian ORDER BY id DESC";

        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                // Ambil data mahasiswa
                String nama = rs.getString("nama");
                String nim = rs.getString("nim");
                String divisi = rs.getString("divisi");

                Mahasiswa mhs = new Mahasiswa(nama, nim, divisi);

                // Ambil data waktu
                LocalDate tanggal = rs.getDate("tanggal").toLocalDate();
                LocalTime jamMulai = rs.getTime("jam_mulai").toLocalTime();
                LocalTime jamSelesai = rs.getTime("jam_selesai").toLocalTime();

                int durasi = rs.getInt("durasi");
                String status = rs.getString("status");
                int id = rs.getInt("id");

                // Bangun object Piket dengan builder
                Piket piket = new Piket(id, tanggal, jamMulai, jamSelesai, durasi, status, mhs);

                list.add(piket);
            }

        } catch (SQLException e) {
            System.out.println("Read gagal: " + e.getMessage());
        }

        return list;
    }
}
