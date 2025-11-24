import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input mahasiswa
        System.out.print("Masukkan NIM : ");
        String nim = input.nextLine();
        System.out.print("Masukkan Nama : ");
        String nama = input.nextLine();

        Mahasiswa m = new Mahasiswa(nim, nama);

        // Input buku pinjaman
        String pilih;
        do {
            System.out.print("\nMasukkan ISBN Buku : ");
            String isbn = input.nextLine();
            System.out.print("Masukkan Judul Buku : ");
            String judul = input.nextLine();

            Buku b = new Buku(isbn, judul);
            m.pinjam(b);

            System.out.print("\nTambah buku lagi? (y/t) : ");
            pilih = input.nextLine();
        } while (pilih.equalsIgnoreCase("y"));

        // Cetak hasil
        System.out.println();
        m.tampilData();
    }
}
