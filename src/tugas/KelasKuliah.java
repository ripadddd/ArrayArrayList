package tugas;

import java.util.ArrayList;

public class KelasKuliah {
    // ArrayList untuk menyimpan banyak objek Mahasiswa
    private ArrayList<Mahasiswa> daftarMahasiswa = new ArrayList<>();

    // Menambah satu mahasiswa ke daftar
    public void tambahMahasiswa(Mahasiswa m) {
        daftarMahasiswa.add(m);
    }

    // Menampilkan semua mahasiswa
    public void tampilkanSemua() {
        System.out.println("== Daftar Mahasiswa ==");
        for (int i = 0; i < daftarMahasiswa.size(); i++) {
            System.out.println((i + 1) + ". " + daftarMahasiswa.get(i).info());
        }
    }

    // Menghitung rata-rata nilai seluruh mahasiswa
    public double hitungRataRata() {
        double total = 0;
        for (Mahasiswa m : daftarMahasiswa) {
            total += m.getNilai();
        }
        return total / daftarMahasiswa.size();
    }

    // Menghitung jumlah mahasiswa yang lulus
    public int jumlahLulus() {
        int jumlah = 0;
        for (Mahasiswa m : daftarMahasiswa) {
            if (m.lulus()) jumlah++;
        }
        return jumlah;
    }

    // Mengembalikan jumlah total mahasiswa
    public int jumlahMahasiswa() {
        return daftarMahasiswa.size();
    }
}
