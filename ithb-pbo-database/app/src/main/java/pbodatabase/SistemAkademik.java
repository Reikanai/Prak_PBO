package pbodatabase;

import pbodatabase.models.*;
import pbodatabase.repository.*;
import java.util.Scanner;
import java.util.List;

public class SistemAkademik {
    private static Scanner scanner = new Scanner(System.in);

    private static JurusanRepository JurusanRepository = new JurusanRepository();

    public static void main(String[] args) {
        boolean isRunning = true;

        while (isRunning) {
            System.out.println("\n===== Aplikasi Sistem Akademik =====");
            System.out.println("1. Menu Jurusan");
            // System.out.println("2. Menu Mahasiswa"); //tba
            System.out.println("0. Keluar");
            System.out.print("Pilih menu : ");
            String pilihan = scanner.nextLine();

            switch (pilihan) {
                case "1":
                    menuJurusan();
                    break;
                case "0":
                    isRunning = false;
                    System.out.println("Selesai.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        }
    }

    private static void menuJurusan() {
        System.out.println("\n--- Menu Jurusan ---");
        System.out.println("1. Tampilkan Semua Jurusan");
        System.out.println("2. Tambah Jurusan Baru");
        System.out.print("Pilih aksi : ");
        String aksi = scanner.nextLine();

        if (aksi.equals("1")) {
            List<Jurusan> dataDariDB = JurusanRepository.ambilSemuaJurusan();

            if (dataDariDB.isEmpty()) {
                System.out.println("Belum ada data jurusan di database.");
            } else {
                System.out.println("\nDaftar Jurusan :");
                for (Jurusan j : dataDariDB) {
                    // ID dihapus, dan getNamaJurusan diganti menjadi getNama()
                    System.out.println("- Kode : " + j.getKodeJurusan() + " | Nama : " + j.getNama());
                }
            }
        } else if (aksi.equals("2")) {
            System.out.print("Masukkan Kode Jurusan (misal: IF) : ");
            String kode = scanner.nextLine();
            System.out.print("Masukkan Nama Jurusan (misal: Informatika) : ");
            String nama = scanner.nextLine();

            Jurusan jurusanBaru = new Jurusan(kode, nama);

            boolean berhasil = JurusanRepository.tambahJurusan(jurusanBaru);
            if (berhasil) {
                System.out.println("Sukses menambahkan jurusan ke database.");
            } else {
                System.out.println("Gagal menambahkan jurusan.");
            }
        }
    }
}