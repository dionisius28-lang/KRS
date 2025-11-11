import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input data mahasiswa
        System.out.print("Masukkan NIM: ");
        String nim = scanner.nextLine();
        System.out.print("Masukkan Nama: ");
        String nama = scanner.nextLine();

        // Buat objek KRS
        KRS krs = new KRS(nim, nama);

        // Input mata kuliah
        while (true) {
            System.out.println("\n=== Menu ===");
            System.out.println("1. Tambah Mata Kuliah");
            System.out.println("2. Cetak KRS");
            System.out.println("3. Setujui KRS");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu (1-4): ");
            
            int pilihan = scanner.nextInt();
            scanner.nextLine(); // consume newline
            
            if (pilihan == 1) {
                System.out.print("Masukkan Kode MK: ");
                String kode = scanner.nextLine();
                System.out.print("Masukkan Nama MK: ");
                String namaMK = scanner.nextLine();
                System.out.print("Masukkan SKS MK: ");
                int sks = scanner.nextInt();
                scanner.nextLine(); // consume newline

                MataKuliah mk = new MataKuliah(kode, namaMK, sks);
                boolean berhasil = krs.tambahMataKuliah(mk);
                
                if (berhasil) {
                    System.out.println("Mata kuliah berhasil ditambahkan!");
                } else {
                    System.out.println("Gagal menambahkan mata kuliah! Total SKS melebihi 24.");
                }
            } 
            else if (pilihan == 2) {
                krs.cetakKRS();
            }
            else if (pilihan == 3) {
                krs.setujuiKRS();
                System.out.println("KRS telah disetujui oleh KPS!");
            }
            else if (pilihan == 4) {
                break;
            }
        }

        scanner.close();
        System.out.println("Program selesai!");
    }
}
