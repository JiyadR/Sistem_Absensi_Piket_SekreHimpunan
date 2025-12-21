package service;

import java.time.Duration;
import java.time.LocalTime;

public class AturanPiketDefault implements AturanPiket {

    private static final int DURASI_MINIMAL = 120;

    @Override
    public int hitungDurasi(LocalTime mulai, LocalTime selesai) {
        Duration durasi = Duration.between(mulai, selesai);
        return (int) durasi.toMinutes();
    }

    @Override
    public String tentukanStatus(int durasi) {
        if (durasi >= DURASI_MINIMAL) {
            return "Memenuhi";
        } else {
            return "Belum Memenuhi";
        }
    }
}
