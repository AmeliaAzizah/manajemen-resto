// Pesanan.java
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class Pesanan {
    private List<MenuItem> items = new ArrayList<>();

    public void tambahItem(MenuItem item) {
        items.add(item);
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public double hitungTotalSebelumDiskon() {
        double total = 0;
        for (MenuItem item : items) {
            // Diskon tidak dihitung sebagai harga
            if (!(item instanceof Diskon)) {
                total += item.getHarga();
            }
        }
        return total;
    }

    public double hitungTotalDiskon() {
        double totalSebelum = hitungTotalSebelumDiskon();
        double totalPersenDiskon = 0;

        for (MenuItem item : items) {
            if (item instanceof Diskon) {
                Diskon d = (Diskon) item;
                totalPersenDiskon += d.getPersentaseDiskon();
            }
        }

        // batasi maksimal 100%
        if (totalPersenDiskon > 100) {
            totalPersenDiskon = 100;
        }

        return totalSebelum * (totalPersenDiskon / 100.0);
    }

    public double hitungTotalSetelahDiskon() {
        double sebelum = hitungTotalSebelumDiskon();
        double diskon = hitungTotalDiskon();
        return sebelum - diskon;
    }

    public void tampilkanStruk() {
        System.out.println("=== STRUK PESANAN ===");
        if (items.isEmpty()) {
            System.out.println("Belum ada item dalam pesanan.");
            return;
        }

        for (MenuItem item : items) {
            if (item instanceof Diskon) {
                Diskon d = (Diskon) item;
                System.out.println("- DISKON: " + d.getNama() + " (" + d.getPersentaseDiskon() + "%)");
            } else {
                System.out.println("- " + item.getNama() + " : Rp" + item.getHarga());
            }
        }

        double totalSebelum = hitungTotalSebelumDiskon();
        double totalDiskon = hitungTotalDiskon();
        double totalSetelah = hitungTotalSetelahDiskon();

        System.out.println("---------------------------");
        System.out.println("Total sebelum diskon : Rp" + totalSebelum);
        System.out.println("Total diskon         : Rp" + totalDiskon);
        System.out.println("Total bayar          : Rp" + totalSetelah);
    }

    public void simpanStrukKeFile(String filename) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            writer.println("=== STRUK PESANAN ===");
            if (items.isEmpty()) {
                writer.println("Belum ada item dalam pesanan.");
            } else {
                for (MenuItem item : items) {
                    if (item instanceof Diskon) {
                        Diskon d = (Diskon) item;
                        writer.println("- DISKON: " + d.getNama() + " (" + d.getPersentaseDiskon() + "%)");
                    } else {
                        writer.println("- " + item.getNama() + " : Rp" + item.getHarga());
                    }
                }
                writer.println("---------------------------");
                double totalSebelum = hitungTotalSebelumDiskon();
                double totalDiskon = hitungTotalDiskon();
                double totalSetelah = hitungTotalSetelahDiskon();

                writer.println("Total sebelum diskon : Rp" + totalSebelum);
                writer.println("Total diskon         : Rp" + totalDiskon);
                writer.println("Total bayar          : Rp" + totalSetelah);
            }
        }
    }

    // Untuk "memuat struk dari file teks" bisa cukup dibaca & ditampilkan lagi:
    public static void tampilkanStrukDariFile(String filename) throws IOException {
        java.io.File file = new java.io.File(filename);
        if (!file.exists()) {
            System.out.println("File struk tidak ditemukan.");
            return;
        }
        try (java.io.BufferedReader reader = new java.io.BufferedReader(new java.io.FileReader(file))) {
            String line;
            System.out.println("=== STRUK DARI FILE ===");
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        }
    }
}
