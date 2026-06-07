// Nama : [NAMA KAMU]
// NPM  : [NPM KAMU]

package tugas;

public class MainTugas {
    public static void main(String[] args) {

        // Array mata kuliah (ukuran tetap, minimal 3)
        String[] mataKuliah = {
            "Pemrograman Berbasis Objek",
            "Basis Data",
            "Algoritma dan Struktur Data"
        };

        System.out.println("== Daftar Mata Kuliah ==");
        for (String mk : mataKuliah) {
            System.out.println("- " + mk);
        }
        System.out.println();

        // Membuat objek pengelola kelas
        KelasKuliah kelas = new KelasKuliah();

        // Menambah minimal 5 mahasiswa
        kelas.tambahMahasiswa(new Mahasiswa("Andi",   "2301001", 85));
        kelas.tambahMahasiswa(new Mahasiswa("Budi",   "2301002", 55));
        kelas.tambahMahasiswa(new Mahasiswa("Citra",  "2301003", 78));
        kelas.tambahMahasiswa(new Mahasiswa("Dina",   "2301004", 40));
        kelas.tambahMahasiswa(new Mahasiswa("Eko",    "2301005", 92));

        // Tampilkan semua mahasiswa
        kelas.tampilkanSemua();
        System.out.println();

        // Tampilkan rata-rata dan jumlah lulus
        System.out.println("Rata-rata nilai : " + kelas.hitungRataRata());
        System.out.println("Jumlah lulus    : " + kelas.jumlahLulus());
        System.out.println("Total mahasiswa : " + kelas.jumlahMahasiswa());
        System.out.println();

        // Tambah satu mahasiswa baru, lalu tampilkan jumlah terbaru
        System.out.println("-- Menambah mahasiswa baru --");
        kelas.tambahMahasiswa(new Mahasiswa("Fajar", "2301006", 67));
        System.out.println("Total mahasiswa sekarang: " + kelas.jumlahMahasiswa());
        System.out.println();

        // Tampilkan ulang semua mahasiswa setelah penambahan
        kelas.tampilkanSemua();
    }
}
