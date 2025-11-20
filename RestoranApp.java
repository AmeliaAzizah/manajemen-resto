// RestoranApp.java
import java.io.IOException;
import java.util.Scanner;

public class RestoranApp {

    private static final String MENU_FILE = "menu_restoran.txt";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        MenuRestoran menu = new MenuRestoran();
        Pesanan pesananAktif = null;

        // Coba muat menu dari file
        try {
            menu.muatDariFile(MENU_FILE);
            System.out.println("Menu berhasil dimuat dari file.");
        } catch (IOException e) {
            System.out.println("Gagal memuat menu dari file: " + e.getMessage());
        }

        boolean running = true;
        while (running) {
            tampilkanMenuUtama();
            System.out.print("Pilih menu: ");
            String pilihan = scanner.nextLine();

            switch (pilihan) {
                case "1":
                    tambahItemBaru(menu, scanner);
                    break;
                case "2":
                    menu.tampilkanMenu();
                    break;
                case "3":
                    pesananAktif = buatPesananBaru(menu, scanner);
                    break;
                case "4":
                    if (pesananAktif == null || pesananAktif.isEmpty()) {
                        System.out.println("Belum ada pesanan yang aktif.");
                    } else {
                        pesananAktif.tampilkanStruk();
                    }
                    break;
                case "5":
                    if (pesananAktif == null || pesananAktif.isEmpty()) {
                        System.out.println("Belum ada pesanan yang aktif.");
                    } else {
                        System.out.print("Masukkan nama file struk (misal: struk1.txt): ");
                        String namaFile = scanner.nextLine();
                        try {
                            pesananAktif.simpanStrukKeFile(namaFile);
                            System.out.println("Struk berhasil disimpan ke file.");
                        } catch (IOException e) {
                            System.out.println("Gagal menyimpan struk: " + e.getMessage());
                        }
                    }
                    break;
                case "6":
                    System.out.print("Masukkan nama file struk yang akan ditampilkan: ");
                    String namaFileStruk = scanner.nextLine();
                    try {
                        Pesanan.tampilkanStrukDariFile(namaFileStruk);
                    } catch (IOException e) {
                        System.out.println("Gagal membaca file struk: " + e.getMessage());
                    }
                    break;
                case "7":
                    // Simpan menu ke file sebelum keluar
                    try {
                        menu.simpanKeFile(MENU_FILE);
                        System.out.println("Menu disimpan. Keluar dari program...");
                    } catch (IOException e) {
                        System.out.println("Gagal menyimpan menu: " + e.getMessage());
                    }
                    running = false;
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }

            System.out.println();
        }

        scanner.close();
    }

    private static void tampilkanMenuUtama() {
        System.out.println("=== APLIKASI MANAJEMEN RESTORAN ===");
        System.out.println("1. Tambah item baru ke menu");
        System.out.println("2. Tampilkan menu restoran");
        System.out.println("3. Buat & input pesanan pelanggan");
        System.out.println("4. Tampilkan struk pesanan aktif");
        System.out.println("5. Simpan struk pesanan ke file");
        System.out.println("6. Tampilkan struk dari file");
        System.out.println("7. Keluar");
    }

    private static void tambahItemBaru(MenuRestoran menu, Scanner scanner) {
        System.out.println("Tambah item baru:");
        System.out.println("1. Makanan");
        System.out.println("2. Minuman");
        System.out.println("3. Diskon");
        System.out.print("Pilih jenis item: ");
        String jenis = scanner.nextLine();

        switch (jenis) {
            case "1":
                System.out.print("Nama makanan: ");
                String namaMakanan = scanner.nextLine();
                System.out.print("Harga: ");
                double hargaMakanan = Double.parseDouble(scanner.nextLine());
                System.out.print("Kategori (misal: Main Course/Snack): ");
                String kategoriMakanan = scanner.nextLine();
                System.out.print("Jenis Makanan (misal: Nasi, Mie, Roti): ");
                String jenisMakanan = scanner.nextLine();

                Makanan m = new Makanan(namaMakanan, hargaMakanan, kategoriMakanan, jenisMakanan);
                menu.tambahItem(m);
                System.out.println("Makanan berhasil ditambahkan.");
                break;
            case "2":
                System.out.print("Nama minuman: ");
                String namaMinuman = scanner.nextLine();
                System.out.print("Harga: ");
                double hargaMinuman = Double.parseDouble(scanner.nextLine());
                System.out.print("Kategori (misal: Coffee/Tea/Juice): ");
                String kategoriMinuman = scanner.nextLine();
                System.out.print("Jenis Minuman (Panas/Dingin): ");
                String jenisMinuman = scanner.nextLine();

                Minuman min = new Minuman(namaMinuman, hargaMinuman, kategoriMinuman, jenisMinuman);
                menu.tambahItem(min);
                System.out.println("Minuman berhasil ditambahkan.");
                break;
            case "3":
                System.out.print("Nama diskon: ");
                String namaDiskon = scanner.nextLine();
                System.out.print("Persentase diskon (misal: 10 untuk 10%): ");
                double persen = Double.parseDouble(scanner.nextLine());

                Diskon d = new Diskon(namaDiskon, persen);
                menu.tambahItem(d);
                System.out.println("Diskon berhasil ditambahkan.");
                break;
            default:
                System.out.println("Jenis item tidak dikenal.");
        }
    }

    private static Pesanan buatPesananBaru(MenuRestoran menu, Scanner scanner) {
        if (menu.isEmpty()) {
            System.out.println("Menu masih kosong, tidak bisa membuat pesanan.");
            return null;
        }

        Pesanan pesanan = new Pesanan();
        boolean selesai = false;

        while (!selesai) {
            menu.tampilkanMenu();
            System.out.println("0. Selesai input pesanan");
            System.out.print("Pilih nomor item yang akan dipesan: ");

            String input = scanner.nextLine();
            if ("0".equals(input)) {
                selesai = true;
            } else {
                try {
                    int index = Integer.parseInt(input) - 1;
                    MenuItem item = menu.getItemByIndex(index); // bisa lempar exception
                    pesanan.tambahItem(item);
                    System.out.println("Item \"" + item.getNama() + "\" ditambahkan ke pesanan.");
                } catch (NumberFormatException e) {
                    System.out.println("Input harus berupa angka.");
                } catch (MenuItemNotFoundException e) {
                    System.out.println(e.getMessage());
                }
            }
            System.out.println();
        }

        System.out.println("Pesanan selesai dibuat.");
        pesanan.tampilkanStruk();
        return pesanan;
    }
}
