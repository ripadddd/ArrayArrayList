package bagian3.perpustakaan;

public class MainPerpustakaan {
    public static void main(String[] args) {
        // Membuat objek pengelola
        Perpustakaan perpus = new Perpustakaan();

        // Membuat objek Buku (sudah pakai 3 parameter: judul, penulis, tahunTerbit)
        perpus.tambahBuku(new Buku("Laskar Pelangi",  "Andrea Hirata", 2005));
        perpus.tambahBuku(new Buku("Bumi Manusia",    "Pramoedya",     1980));
        perpus.tambahBuku(new Buku("Negeri 5 Menara", "Ahmad Fuadi",   2009));
        perpus.tambahBuku(new Buku("Perahu Kertas",   "Dee Lestari",   2009));

        perpus.tampilkanKoleksi();
        System.out.println();

        // Pinjam buku
        perpus.pinjamBuku("Bumi Manusia");
        perpus.pinjamBuku("Bumi Manusia");  // coba pinjam kedua kali
        System.out.println();

        // Latihan 3.4 No. 1: Kembalikan buku
        perpus.kembalikanBuku("Bumi Manusia");
        System.out.println();

        // Tampilkan koleksi terbaru
        perpus.tampilkanKoleksi();
        System.out.println("Buku tersedia: " + perpus.jumlahTersedia());
        System.out.println();

        // Latihan 3.4 No. 3: Cari berdasarkan penulis
        perpus.cariPenulis("Dee Lestari");
    }
}
