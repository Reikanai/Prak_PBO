package pbodatabase.models;

import pbodatabase.enums.UserStatus;
import pbodatabase.enums.UserType;
import java.time.LocalDate;

public class DosenTetap extends Karyawan {
    private double gajiPokok;
    private double honorPerSks;
    private int totalSksBulanIni;

    public DosenTetap(String nomorInduk, String email, String password, UserStatus status, String nama,
            LocalDate tanggalMasuk, LocalDate tanggalKeluar, double gajiPokok, double honorPerSks) {
        super(nomorInduk, email, password, status, UserType.DOSEN_TETAP, nama, tanggalMasuk, tanggalKeluar);
        this.gajiPokok = gajiPokok;
        this.honorPerSks = honorPerSks;
        this.totalSksBulanIni = 0;
    }

    public void setTotalSksBulanIni(int sks) {
        this.totalSksBulanIni = sks;
    }

    public double getGajiPokok() {
        return gajiPokok;
    }

    public double getHonorPerSks() {
        return honorPerSks;
    }

    @Override
    public double hitungGaji() {
        return gajiPokok + (honorPerSks * totalSksBulanIni);
    }
}