package pbodatabase.models;

import pbodatabase.enums.UserStatus;
import pbodatabase.enums.UserType;
import java.time.LocalDate;

public class DosenHonorer extends Karyawan {
    private double honorPerSks;
    private int totalSksBulanIni;

    public DosenHonorer(String nomorInduk, String email, String password, UserStatus status, String nama,
            LocalDate tanggalMasuk, LocalDate tanggalKeluar, double honorPerSks) {
        super(nomorInduk, email, password, status, UserType.DOSEN_HONORER, nama, tanggalMasuk, tanggalKeluar);
        this.honorPerSks = honorPerSks;
        this.totalSksBulanIni = 0;
    }

    public void setTotalSksBulanIni(int sks) {
        this.totalSksBulanIni = sks;
    }

    public double getHonorPerSks() {
        return honorPerSks;
    }

    @Override
    public double hitungGaji() {
        return honorPerSks * totalSksBulanIni;
    }
}