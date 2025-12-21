package service;

import java.time.LocalTime;

public interface AturanPiket {

    int hitungDurasi(LocalTime mulai, LocalTime selesai);

    String tentukanStatus(int durasi);

}
