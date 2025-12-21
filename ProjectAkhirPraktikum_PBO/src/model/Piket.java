package model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Piket {
    private int id;               
    private LocalDate tanggal;
    private LocalTime jamMulai;
    private LocalTime jamSelesai;
    private int durasi;             
    private String status;          
    private Mahasiswa mahasiswa;    

    public Piket(LocalDate tanggal, LocalTime jamMulai, LocalTime jamSelesai,
                 int durasi, String status, Mahasiswa mahasiswa) {
        this.tanggal = tanggal;
        this.jamMulai = jamMulai;
        this.jamSelesai = jamSelesai;
        this.durasi = durasi;
        this.status = status;
        this.mahasiswa = mahasiswa;
    }

    public Piket(int id, LocalDate tanggal, LocalTime jamMulai, LocalTime jamSelesai,
                 int durasi, String status, Mahasiswa mahasiswa) {
        this.id = id;
        this.tanggal = tanggal;
        this.jamMulai = jamMulai;
        this.jamSelesai = jamSelesai;
        this.durasi = durasi;
        this.status = status;
        this.mahasiswa = mahasiswa;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDate getTanggal() {
        return tanggal;
    }

    public void setTanggal(LocalDate tanggal) {
        this.tanggal = tanggal;
    }

    public LocalTime getJamMulai() {
        return jamMulai;
    }

    public void setJamMulai(LocalTime jamMulai) {
        this.jamMulai = jamMulai;
    }

    public LocalTime getJamSelesai() {
        return jamSelesai;
    }

    public void setJamSelesai(LocalTime jamSelesai) {
        this.jamSelesai = jamSelesai;
    }

    public int getDurasi() {
        return durasi;
    }

    public void setDurasi(int durasi) {
        this.durasi = durasi;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Mahasiswa getMahasiswa() {
        return mahasiswa;
    }

    public void setMahasiswa(Mahasiswa mahasiswa) {
        this.mahasiswa = mahasiswa;
    }

    @Override
    public String toString() {
        return mahasiswa.getNama() + " - " + durasi + " menit (" + status + ")";
    }
}
