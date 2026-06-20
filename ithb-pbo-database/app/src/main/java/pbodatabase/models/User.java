package pbodatabase.models;

import pbodatabase.enums.UserStatus;
import pbodatabase.enums.UserType;
import java.time.LocalDate;

public abstract class User {
    private String nomorInduk;
    private String email;
    private String password;
    private UserStatus status;
    private UserType type;
    private String nama;
    private LocalDate tanggalMasuk;
    private LocalDate tanggalKeluar; // Bisa jadi null jika belum keluar/lulus

    public User(String nomorInduk, String email, String password, UserStatus status, UserType type, String nama,
            LocalDate tanggalMasuk, LocalDate tanggalKeluar) {
        this.nomorInduk = nomorInduk;
        this.email = email;
        this.password = password;
        this.status = status;
        this.type = type;
        this.nama = nama;
        this.tanggalMasuk = tanggalMasuk;
        this.tanggalKeluar = tanggalKeluar;
    }

    // getter & Setter
    public String getNomorInduk() {
        return nomorInduk;
    }

    public void setNomorInduk(String nomorInduk) {
        this.nomorInduk = nomorInduk;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public UserStatus getStatus() {
        return status;
    }

    public void setStatus(UserStatus status) {
        this.status = status;
    }

    public UserType getType() {
        return type;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public LocalDate getTanggalMasuk() {
        return tanggalMasuk;
    }

    public void setTanggalMasuk(LocalDate tanggalMasuk) {
        this.tanggalMasuk = tanggalMasuk;
    }

    public LocalDate getTanggalKeluar() {
        return tanggalKeluar;
    }

    public void setTanggalKeluar(LocalDate tanggalKeluar) {
        this.tanggalKeluar = tanggalKeluar;
    }
}