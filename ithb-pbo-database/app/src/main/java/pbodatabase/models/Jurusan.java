package pbodatabase.models;

public class Jurusan {
    private String kodeJurusan;
    private String nama;

    public Jurusan(String kodeJurusan, String nama) {
        this.kodeJurusan = kodeJurusan;
        this.nama = nama;
    }

    public String getKodeJurusan() {
        return kodeJurusan;
    }

    public void setKodeJurusan(String kodeJurusan) {
        this.kodeJurusan = kodeJurusan;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }
}