package model;

public class Mahasiswa {
    private String nama;
    private String nim;
    private String divisi;

    public Mahasiswa(String nama, String nim, String divisi) {
        this.nama = nama;
        this.nim = nim;
        this.divisi = divisi;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getNim() {
        return nim;
    }

    public void setNim(String nim) {
        this.nim = nim;
    }

    public String getDivisi() {
        return divisi;
    }

    public void setDivisi(String divisi) {
        this.divisi = divisi;
    }

    @Override
    public String toString() {
        return nama + " (" + nim + ") - " + divisi;
    }
}
