package Tugas;

import java.util.ArrayList;

public class KelasKuliah {
    private ArrayList<Mahasiswa> daftarMahasiswa = new ArrayList<>();

    public void tambahMahasiswa(Mahasiswa mhs) {
        daftarMahasiswa.add(mhs);
    }

    public int getJumlahMahasiswa() {
        return daftarMahasiswa.size();
    }

    public double hitungRataRata() {
        if (daftarMahasiswa.isEmpty()) {
            return 0;
        }
        
        double totalNilai = 0;
        for (Mahasiswa mhs : daftarMahasiswa) {
            totalNilai += mhs.getNilai();
        }
        return totalNilai / daftarMahasiswa.size();
    }

    public int jumlahLulus() {
        int count = 0;
        for (Mahasiswa mhs : daftarMahasiswa) {
            if (mhs.lulus()) {
                count++;
            }
        }
        return count;
    }

    public void tampilkanSemua() {
        System.out.println("=================================================");
        System.out.printf("%-15s | %-12s | %-6s | %-8s\n", "Nama", "NPM", "Nilai", "Status");
        System.out.println("=================================================");
        
        for (Mahasiswa mhs : daftarMahasiswa) {
            String status = mhs.lulus() ? "Lulus" : "Tidak Lulus";
            System.out.printf("%-15s | %-12s | %-6.1f | %-8s\n", mhs.getNama(), mhs.getNpm(), mhs.getNilai(), status);
        }
        System.out.println("=================================================");
    }
}
