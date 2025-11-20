// Minuman.java
public class Minuman extends MenuItem {
    private String jenisMinuman; // misal: Panas, Dingin

    public Minuman(String nama, double harga, String kategori, String jenisMinuman) {
        // Memanggil konstruktor superclass
        super(nama, harga, kategori);
        this.jenisMinuman = jenisMinuman;
    }

    public String getJenisMinuman() {
        return jenisMinuman;
    }

    public void setJenisMinuman(String jenisMinuman) {
        this.jenisMinuman = jenisMinuman;
    }

    @Override
    public void tampilMenu() {
        System.out.println("[MINUMAN] " + getNama() +
                " | Jenis: " + jenisMinuman +
                " | Kategori: " + getKategori() +
                " | Harga: Rp" + getHarga());
    }
}