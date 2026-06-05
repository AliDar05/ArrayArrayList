// Nama : Ahmad Haidar Ali
// NPM  : 2410010303

package Tugas;

public class MainTugas {
    public static void main(String[] args) {
        String[] mataKuliah = {"Pemrograman Berorientasi Objek", "Struktur Data", "Basis Data"};
        
        System.out.println("=== Daftar Mata Kuliah ===");
        for (int i = 0; i < mataKuliah.length; i++) {
            System.out.println((i + 1) + ". " + mataKuliah[i]);
        }
        System.out.println();

        KelasKuliah kelas = new KelasKuliah();

        kelas.tambahMahasiswa(new Mahasiswa("Haidar", "2410010001", 50.0));
        kelas.tambahMahasiswa(new Mahasiswa("Rasyid", "2410010002", 80.0));
        kelas.tambahMahasiswa(new Mahasiswa("Adil", "2410010003", 75.0));
        kelas.tambahMahasiswa(new Mahasiswa("Raffly", "2410010004", 40.0));
        kelas.tambahMahasiswa(new Mahasiswa("Dicky", "2410010005", 90.0));

        System.out.println("=== Data Mahasiswa Awal ===");
        kelas.tampilkanSemua();

        System.out.printf("Rata-rata Nilai Kelas : %.2f\n", kelas.hitungRataRata());
        System.out.println("Jumlah Mahasiswa Lulus: " + kelas.jumlahLulus());
        System.out.println("Total Data Mahasiswa  : " + kelas.getJumlahMahasiswa());
        System.out.println();

        kelas.tambahMahasiswa(new Mahasiswa("Arsyad", "2026006", 65.0));

        System.out.println("=== Data Mahasiswa Terbaru ===");
        kelas.tampilkanSemua();
        System.out.printf("Rata-rata Nilai Terbaru : %.2f\n", kelas.hitungRataRata());
        System.out.println("Jumlah Mahasiswa Lulus  : " + kelas.jumlahLulus());
        System.out.println("Jumlah Data Terbaru     : " + kelas.getJumlahMahasiswa() + " mahasiswa.");
    }
}
