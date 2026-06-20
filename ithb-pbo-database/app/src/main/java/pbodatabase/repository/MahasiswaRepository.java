package pbodatabase.repository;

import pbodatabase.models.Mahasiswa;
import pbodatabase.AppConfig;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;

public class MahasiswaRepository {

    public List<Mahasiswa> ambilSemuaMahasiswa() {
        List<Mahasiswa> listMahasiswa = new ArrayList<>();
        return listMahasiswa;
    }
}