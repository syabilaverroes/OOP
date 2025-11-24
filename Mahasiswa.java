import java.util.ArrayList;

public class Mahasiswa {
    private String nim;
    private String nama;
    private ArrayList<Buku> daftarPinjam = new ArrayList<>();

    public Mahasiswa(String nim, String nama) {
        this.nim = nim;
        this.nama = nama;
    }

    // Method pinjam buku
    public void pinjam(Buku buku) {
        daftarPinjam.add(buku);
    }

    // Menampilkan data mahasiswa dan buku yang dipinjam
    public void tampilData() {
        System.out.println("==================================================");
        System.out.println("Nim   : " + nim);
        System.out.println("Nama  : " + nama);
        System.out.println("--------------------------------------------------");
        System.out.printf("| %-3s | %-20s | %-20s |\n", "No", "Isbn", "Judul");
        System.out.println("--------------------------------------------------");

        int no = 1;
        for (Buku b : daftarPinjam) {
            System.out.printf("| %-3d | %-20s | %-20s |\n", no, b.getIsbn(), b.getJudul());
            no++;
        }
        System.out.println("--------------------------------------------------");
    }
}
