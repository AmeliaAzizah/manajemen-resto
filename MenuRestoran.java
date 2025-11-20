// MenuRestoran.java
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class MenuRestoran {
    private List<MenuItem> items = new ArrayList<>();

    public void tambahItem(MenuItem item) {
        items.add(item);
    }

    public void tampilkanMenu() {
        if (items.isEmpty()) {
            System.out.println("Menu masih kosong.");
            return;
        }
        System.out.println("=== DAFTAR MENU RESTORAN ===");
        for (int i = 0; i < items.size(); i++) {
            System.out.print((i + 1) + ". ");
            // Polymorphism: masing-masing kelas punya implementasi tampilMenu()
            items.get(i).tampilMenu();
        }
    }

    public MenuItem getItemByIndex(int index) throws MenuItemNotFoundException {
        if (index < 0 || index >= items.size()) {
            throw new MenuItemNotFoundException("Item dengan index " + (index + 1) + " tidak ditemukan.");
        }
        return items.get(index);
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    // Format file sederhana: tipe|nama|harga|kategori|atributTambahan
    public void simpanKeFile(String filename) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            for (MenuItem item : items) {
                if (item instanceof Makanan) {
                    Makanan m = (Makanan) item;
                    writer.println("MAKANAN|" + m.getNama() + "|" + m.getHarga() + "|" +
                            m.getKategori() + "|" + m.getJenisMakanan());
                } else if (item instanceof Minuman) {
                    Minuman m = (Minuman) item;
                    writer.println("MINUMAN|" + m.getNama() + "|" + m.getHarga() + "|" +
                            m.getKategori() + "|" + m.getJenisMinuman());
                } else if (item instanceof Diskon) {
                    Diskon d = (Diskon) item;
                    writer.println("DISKON|" + d.getNama() + "|" + d.getPersentaseDiskon());
                }
            }
        }
    }

    public void muatDariFile(String filename) throws IOException {
        items.clear();
        File file = new File(filename);
        if (!file.exists()) {
            // kalau file belum ada, anggap saja menu kosong
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length == 0) continue;

                String tipe = parts[0];
                if ("MAKANAN".equalsIgnoreCase(tipe) && parts.length >= 5) {
                    String nama = parts[1];
                    double harga = Double.parseDouble(parts[2]);
                    String kategori = parts[3];
                    String jenis = parts[4];
                    items.add(new Makanan(nama, harga, kategori, jenis));
                } else if ("MINUMAN".equalsIgnoreCase(tipe) && parts.length >= 5) {
                    String nama = parts[1];
                    double harga = Double.parseDouble(parts[2]);
                    String kategori = parts[3];
                    String jenis = parts[4];
                    items.add(new Minuman(nama, harga, kategori, jenis));
                } else if ("DISKON".equalsIgnoreCase(tipe) && parts.length >= 3) {
                    String nama = parts[1];
                    double persen = Double.parseDouble(parts[2]);
                    items.add(new Diskon(nama, persen));
                }
            }
        }
    }
}
