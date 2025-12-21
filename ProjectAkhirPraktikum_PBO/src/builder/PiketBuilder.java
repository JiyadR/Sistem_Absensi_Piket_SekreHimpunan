package builder;

import java.time.LocalDate;
import java.time.LocalTime;

import model.Mahasiswa;
import model.Piket;
import service.AturanPiket;
import service.AturanPiketDefault;

public class PiketBuilder {

    private LocalDate tanggal;
    private LocalTime jamMulai;
    private LocalTime jamSelesai;
    private Mahasiswa mahasiswa;
    
    private AturanPiket aturan = new AturanPiketDefault();

    public PiketBuilder setTanggal(LocalDate tanggal) {
        this.tanggal = tanggal;
        return this;
    }

    public PiketBuilder setJamMulai(LocalTime jamMulai) {
        this.jamMulai = jamMulai;
        return this;
    }

    public PiketBuilder setJamSelesai(LocalTime jamSelesai) {
        this.jamSelesai = jamSelesai;
        return this;
    }

    public PiketBuilder setMahasiswa(Mahasiswa mahasiswa) {
        this.mahasiswa = mahasiswa;
        return this;
    }

    public Piket build() {
        if (mahasiswa == null || tanggal == null || jamMulai == null || jamSelesai == null) {
            throw new IllegalStateException("Semua data harus diisi sebelum membangun Piket.");
        }
        int durasi = aturan.hitungDurasi(jamMulai, jamSelesai);
        String status = aturan.tentukanStatus(durasi);
        return new Piket(tanggal, jamMulai, jamSelesai, durasi, status, mahasiswa);
    }
}
