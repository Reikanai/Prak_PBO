package pbodatabase.models;

public class MataKuliah {
    private String kodeMataKuliah;
    private String nama;
    private int sks;
    private String kodeJurusan;

    public MataKuliah(String kodeMataKuliah, String nama, int sks, String kodeJurusan) {
        this.kodeMataKuliah = kodeMataKuliah;
        this.nama = nama;
        this.sks = sks;
        this.kodeJurusan = kodeJurusan;
    }

    public String getKodeMataKuliah() {
        return kodeMataKuliah;
    }

    public String getNama() {
        return nama;
    }

    public int getSks() {
        return sks;
    }

    public String getKodeJurusan() {
        return kodeJurusan;
    }
}