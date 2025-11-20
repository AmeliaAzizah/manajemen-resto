// Makanan.java
public class Makanan extends MenuItem {
    private String jenisMakanan; // misal: Main Course, Appetizer, Dessert

    public Makanan(String nama, double harga, String kategori, String jenisMakanan) {
        // Memanggil konstruktor superclass
        super(nama, harga, kategori);
        this.jenisMakanan = jenisMakanan;
    }

    public String getJenisMakanan() {
        return jenisMakanan;
    }

    public void setJenisMakanan(String jenisMakanan) {
        this.jenisMakanan = jenisMakanan;
    }

    @Override
    public void tampilMenu() {
        System.out.println("[MAKANAN] " + getNama() +
                " | Jenis: " + jenisMakanan +
                " | Kategori: " + getKategori() +
                " | Harga: Rp" + getHarga());
    }
}