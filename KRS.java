import java.util.ArrayList;
import java.util.List;

public class KRS {
    private String nim;
    private String nama;
    private List<MataKuliah> daftarMataKuliah;
    private boolean isDisetujui;
    private static final int MAX_SKS = 24;

    public KRS(String nim, String nama) {
        this.nim = nim;
        this.nama = nama;
        this.daftarMataKuliah = new ArrayList<>();
        this.isDisetujui = false;
    }

    public boolean tambahMataKuliah(MataKuliah mk) {
        int totalSKS = hitungTotalSKS() + mk.getSks();
        if (totalSKS <= MAX_SKS) {
            daftarMataKuliah.add(mk);
            return true;
        }
        return false;
    }

    private int hitungTotalSKS() {
        int total = 0;
        for (MataKuliah mk : daftarMataKuliah) {
            total += mk.getSks();
        }
        return total;
    }

    public void setujuiKRS() {
        this.isDisetujui = true;
    }

    public void cetakKRS() {
        System.out.println("\n=== KARTU RENCANA STUDI ===");
        System.out.println("NIM: " + nim);
        System.out.println("Nama: " + nama);
        System.out.println("\nDaftar Mata Kuliah:");
        System.out.println("--------------------");
        
        for (MataKuliah mk : daftarMataKuliah) {
            System.out.println(mk.toString());
        }
        
        System.out.println("\nTotal SKS: " + hitungTotalSKS());
        
        System.out.println("\nStatus: " + (isDisetujui ? "Disetujui" : "Belum Disetujui"));
        
        if (isDisetujui) {
            System.out.println("\nTTD KPS");
            System.out.println("-------------");
            System.out.println("KPS Program Studi");
        }
    }
}
