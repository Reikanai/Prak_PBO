package pbodatabase.models;

import pbodatabase.enums.UserStatus;
import pbodatabase.enums.UserType;
import java.time.LocalDate;

public class Mahasiswa extends User {
    private String kodeJurusan;

    public Mahasiswa(String nomorInduk, String email, String password, UserStatus status, String nama,
            LocalDate tanggalMasuk, LocalDate tanggalKeluar, String kodeJurusan) {
        super(nomorInduk, email, password, status, UserType.MAHASISWA, nama, tanggalMasuk, tanggalKeluar);
        this.kodeJurusan = kodeJurusan;
    }

    public String getKodeJurusan() {
        return kodeJurusan;
    }

    public void setKodeJurusan(String kodeJurusan) {
        this.kodeJurusan = kodeJurusan;
    }
}