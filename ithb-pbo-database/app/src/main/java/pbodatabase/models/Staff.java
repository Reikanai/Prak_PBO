package pbodatabase.models;

import pbodatabase.enums.UserStatus;
import pbodatabase.enums.UserType;
import java.time.LocalDate;

public class Staff extends Karyawan {
    private double gajiPokok;

    public Staff(String nomorInduk, String email, String password, UserStatus status, String nama,
            LocalDate tanggalMasuk, LocalDate tanggalKeluar, double gajiPokok) {
        super(nomorInduk, email, password, status, UserType.STAFF, nama, tanggalMasuk, tanggalKeluar);
        this.gajiPokok = gajiPokok;
    }

    public double getGajiPokok() {
        return gajiPokok;
    }

    @Override
    public double hitungGaji() {
        return gajiPokok;
    }
}