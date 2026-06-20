package pbodatabase.models;

import pbodatabase.enums.UserStatus;
import pbodatabase.enums.UserType;
import java.time.LocalDate;

public abstract class Karyawan extends User {
    public Karyawan(String nomorInduk, String email, String password, UserStatus status, UserType type, String nama,
            LocalDate tanggalMasuk, LocalDate tanggalKeluar) {
        super(nomorInduk, email, password, status, type, nama, tanggalMasuk, tanggalKeluar);
    }

    public abstract double hitungGaji();
}