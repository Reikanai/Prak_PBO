package pbodatabase.models;

public class MahasiswaMataKuliah {
    private String nomorInduk;
    private String kodeMataKuliah;
    private Double nilai; // Menggunakan Double agar bisa bernilai null (jika belum keluar nilainya)

    public MahasiswaMataKuliah(String nomorInduk, String kodeMataKuliah, Double nilai) {
        this.nomorInduk = nomorInduk;
        this.kodeMataKuliah = kodeMataKuliah;
        this.nilai = nilai;
    }

    public String getNomorInduk() {
        return nomorInduk;
    }

    public String getKodeMataKuliah() {
        return kodeMataKuliah;
    }

    public Double getNilai() {
        return nilai;
    }

    public void setNilai(Double nilai) {
        this.nilai = nilai;
    }
}