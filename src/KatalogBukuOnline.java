import java.util.ArrayList;
import java.util.Scanner;

class Buku {
    private String judul;
    private String penulis;
    private String penerbit;
    private int tahunTerbit;
    private double harga;

    public Buku(String judul, String penulis, String penerbit, int tahunTerbit, double harga) {
        this.judul = judul;
        this.penulis = penulis;
        this.penerbit = penerbit;
        this.tahunTerbit = tahunTerbit;
        this.harga = harga;
    }

    public String getJudul() {
        return judul;
    }

    public void tampilkanInfo() {
        System.out.println("Judul      : " + judul);
        System.out.println("Penulis    : " + penulis);
        System.out.println("Penerbit   : " + penerbit);
        System.out.println("Tahun      : " + tahunTerbit);
        System.out.println("Harga      : Rp " + harga);
        System.out.println("---------------------------------");
    }
}

public class KatalogBukuOnline {
    private static ArrayList<Buku> daftarBuku = new ArrayList<>();
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int pilihan;

        do {
            tampilkanMenu();
            System.out.print("Pilih menu (1-5): ");
            pilihan = input.nextInt();
            input.nextLine(); // membersihkan buffer

            switch (pilihan) {
                case 1:
                    tampilkanDaftarBuku();
                    break;
                case 2:
                    tambahBuku();
                    break;
                case 3:
                    cariBuku();
                    break;
                case 4:
                    hapusBuku();
                    break;
                case 5:
                    System.out.println("Terima kasih telah menggunakan aplikasi!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        } while (pilihan != 5);
    }

    private static void tampilkanMenu() {
        System.out.println("\n===== APLIKASI KATALOG BUKU ONLINE =====");
        System.out.println("1. Tampilkan Daftar Buku");
        System.out.println("2. Tambah Buku");
        System.out.println("3. Cari Buku");
        System.out.println("4. Hapus Buku");
        System.out.println("5. Keluar");
        System.out.println("========================================");
    }

    private static void tampilkanDaftarBuku() {
        if (daftarBuku.isEmpty()) {
            System.out.println("Belum ada buku di katalog.");
        } else {
            System.out.println("\n=== DAFTAR BUKU ===");
            for (int i = 0; i < daftarBuku.size(); i++) {
                System.out.println("No: " + (i + 1));
                daftarBuku.get(i).tampilkanInfo();
            }
        }
    }

    private static void tambahBuku() {
        System.out.print("Masukkan judul buku: ");
        String judul = input.nextLine();
        System.out.print("Masukkan nama penulis: ");
        String penulis = input.nextLine();
        System.out.print("Masukkan penerbit: ");
        String penerbit = input.nextLine();
        System.out.print("Masukkan tahun terbit: ");
        int tahun = input.nextInt();
        System.out.print("Masukkan harga: ");
        double harga = input.nextDouble();
        input.nextLine();

        Buku bukuBaru = new Buku(judul, penulis, penerbit, tahun, harga);
        daftarBuku.add(bukuBaru);
        System.out.println("Buku berhasil ditambahkan ke katalog!");
    }

    private static void cariBuku() {
        System.out.print("Masukkan judul buku yang dicari: ");
        String keyword = input.nextLine().toLowerCase();
        boolean ditemukan = false;

        for (Buku b : daftarBuku) {
            if (b.getJudul().toLowerCase().contains(keyword)) {
                System.out.println("\n=== BUKU DITEMUKAN ===");
                b.tampilkanInfo();
                ditemukan = true;
            }
        }

        if (!ditemukan) {
            System.out.println("Buku dengan judul tersebut tidak ditemukan.");
        }
    }

    private static void hapusBuku() {
        tampilkanDaftarBuku();
        if (daftarBuku.isEmpty()) return;

        System.out.print("Masukkan nomor buku yang ingin dihapus: ");
        int index = input.nextInt() - 1;

        if (index >= 0 && index < daftarBuku.size()) {
            daftarBuku.remove(index);
            System.out.println("Buku berhasil dihapus dari katalog!");
        } else {
            System.out.println("Nomor buku tidak valid.");
        }
    }
}

