import java.util.Scanner;

public class Main {
    static Menu[] daftarMenu = new Menu[100];
    static int jumlahMenu = 0;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        inisialisasiMenuAWal();

        boolean isRunning = true;

        do { 
            System.out.println("\n================================");
            System.out.println("   RESTORAN KITA SEDERHANA    ");
            System.out.println("================================");
            System.out.println("1. Pemesanan");
            System.out.println("2. Manajemen Menu");
            System.out.println("3. Keluar");
            System.out.println("Pilih Aksi (1/2/3):");
            String pilihan = scanner.nextLine();

            switch (pilihan) {
                case "1":
                    menuPesan(scanner);
                    break;
                case "2":
                    menuManajemen(scanner);
                    break;
                case "3":
                    System.out.println("Terima Kasih Telah Menggunakan Sistem");
                    isRunning = false;
                    break;
                default:
                    System.out.println("Input Tidak Valid. Coba Lagi");
                    break;
            }
        } while (isRunning);

        scanner.close();
    }

    static void inisialisasiMenuAWal() {
        daftarMenu[jumlahMenu++] = new Menu("Nasi Padang", 25000, "Makanan");
        daftarMenu[jumlahMenu++] = new Menu("Ayam Bakar", 20000, "Makanan");
        daftarMenu[jumlahMenu++] = new Menu("Sate Ayam", 15000, "Makanan");
        daftarMenu[jumlahMenu++] = new Menu("Nasi Goreng", 12000, "Makanan");

        daftarMenu[jumlahMenu++] = new Menu("Es Teh Manis", 5000, "Minuman");
        daftarMenu[jumlahMenu++] = new Menu("Es Jeruk", 7000, "Minuman");
        daftarMenu[jumlahMenu++] = new Menu("Kopi Susu", 10000, "Minuman");
        daftarMenu[jumlahMenu++] = new Menu("Air Mineral", 4000, "Minuman");
    }

    static void tampilkanMenuRestoran(){
        System.out.println("\n--- DAFTAR MENU RESTORAN ---");
        System.out.println("[ Makanan ]");
        for (int i = 0; i < jumlahMenu; i++) {
            if (daftarMenu[i].kategori.equalsIgnoreCase("Makanan")){
                System.out.println((i + 1) + ". " + daftarMenu[i].nama + " \t-Rp " + daftarMenu[i].harga);
            }
        }
        System.out.println("[ Minuman ]");
        for (int i = 0; i < jumlahMenu; i++) {
            if (daftarMenu[i].kategori.equalsIgnoreCase("Minuman")){
                System.out.println((i + 1) + ". " + daftarMenu[i].nama + " \t-Rp " + daftarMenu[i].harga);
            }
        }
        System.out.println("-------------------------------");
    }

    static void menuPesan(Scanner scanner) {
        int[] pesananId = new int[100];
        int[] pesananQty = new int[100];
        int jumlahPesanan = 0;

        tampilkanMenuRestoran();
        System.out.println("\n[ Info ] Ketik 'selesai pada input nomor menu untuk  mengakhiri pesanan.");

        while (true) { 
            System.out.println("Masukkan Nomor Menu yang dipesan: ");
            String inputMenu = scanner.nextLine();

            if (inputMenu.equalsIgnoreCase("selesai")) {
                break;
            } try {
                int idPilih = Integer.parseInt(inputMenu) - 1;

                if (idPilih >= 0 && idPilih < jumlahMenu) {
                    System.out.println("Masukkan jumlah Porsi untuk " + daftarMenu[idPilih].nama + ":");
                    int qty = Integer.parseInt(scanner.nextLine());

                    if (qty > 0) {
                        pesananId[jumlahPesanan] = idPilih;
                        pesananQty[jumlahPesanan] = qty;
                        jumlahPesanan++;

                        System.out.println(">> " + daftarMenu[idPilih].nama + " berhasil ditambahkan ke pesanan.");
                    } else {
                        System.out.println("Jumlah harus lebih dari 0");
                    }
                } else {
                    System.out.println("Nomor menu tidak ditemukan di daftar, silahkan input kembali");
                }
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka atau kata 'selesai', silahkan coba lagi.");
            }
        }
        
        if (jumlahPesanan > 0) {
            cetakStruk(pesananId, pesananQty, jumlahPesanan);
        } else {
            System.out.println("Anda tidak memesan apa pun.");
        }
    }

    static void cetakStruk(int[] pesananId, int[] pesananQty, int jumlahPesanan){
        double subtotal =  0;

        System.out.println("\n=======================================");
        System.out.println("             STRUK PESANAN               ");
        System.out.println("\n=======================================");

        for (int i = 0; i < jumlahPesanan; i++){
            Menu menuDipesan = daftarMenu[pesananId[i]];
            double totalPerItem = menuDipesan.harga * pesananQty[i];
            subtotal += totalPerItem;

            System.out.println(menuDipesan.nama + " x" + pesananQty[i]);
            System.out.println("@ Rp " + menuDipesan.harga + " \t\t\tRp " + totalPerItem);
        }

        System.out.println("---------------------------------------");
        System.out.println("Subtotal\t\t\t: Rp " + subtotal);

        double diskon = 0;
        if (subtotal > 100000) {
            diskon = subtotal *  0.10;
            System.out.println("Diskon Spesial (10%) \t\t: -Rp " + diskon);
        } else {
            System.out.println("Diskon \t\t\t\t: Rp 0");
        }

        double dasarPajak = subtotal - diskon;
        double pajak = dasarPajak * 0.10;
        double layanan = 20000;

        System.out.println("Pajak (10%)\t\t\t: Rp " + pajak);
        System.out.println("Biaya Pelayanan\t\t\t: Rp " + layanan);

        if (subtotal > 50000) {
            String bonusMinuman = "Es Teh Manis";

            for (int i = 0; i < jumlahPesanan; i++){
                if (daftarMenu[pesananId[i]].kategori.equalsIgnoreCase("Minuman")) {
                    bonusMinuman = daftarMenu[pesananId[i]].nama;
                    break;
                }
            }

            System.out.println("\n***PROMO BELI 1 GRATIS 1***");
            System.out.println("Gratis 1x \t\t\t: " + bonusMinuman);
        }

        double totalAkhir = dasarPajak + pajak + layanan;
        System.out.println("=======================================");
        System.out.println("TOTAL BAYAR \t\t\t: Rp " + totalAkhir);
        System.out.println("=======================================");
    }

    static void menuManajemen(Scanner scanner) {
        boolean diMenuPemilik = true;
        while (diMenuPemilik) {
            System.out.println("\n--- MANAJEMEN MENU RESTORAN ---");
            System.out.println("1, Tambah Menu Baru");
            System.out.println("2, Ubah Harga Menu");
            System.out.println("3, Hapus Menu");
            System.out.println("4, Kembali Ke Menu Utama");
            System.out.println("Pilih aksi (1/2/3/4): ");
            String aksi = scanner.nextLine();

            switch (aksi) {
                case "1":
                    tambahMenu(scanner);
                    break;
                case "2":
                    ubahHarga(scanner);
                    break;
                case "3":
                    hapusMenu(scanner);
                    break;
                case "4":
                    diMenuPemilik = false;
                    break;    
                default:
                    System.out.println("Input tidak valid");
                break;
            }
        }
    }

    static void tambahMenu(Scanner scanner){
        System.out.print("Berapa banyak menu yang ingin ditambahkan? ");
        int n;
        try {
            n = Integer.parseInt(scanner.nextLine());
        } catch (Exception e) {
            System.out.println("Input harus angka"); return;
        }

        for (int i = 0; i < n; i++){
            System.out.println("\nMenu ke-" + (i + 1));
            System.out.println("Nama Menu\t:");
            String nama = scanner.nextLine();
            System.out.println("Harga\t\t: ");
            double harga = Double.parseDouble(scanner.nextLine());

            System.out.println("Kategori (Makanan/Minuman): ");
            String kategori = scanner.nextLine();

            daftarMenu[jumlahMenu] = new Menu(nama, harga, kategori);
            jumlahMenu++;
            System.out.println(">> Menu berhasil ditambahkan!");
        }
    }

    static void ubahHarga(Scanner scanner){
        tampilkanMenuRestoran();
        while (true) { 
            System.out.println("Pilih Nomor Menu yang harganya ingin diubah (atau '0' untuk batal): ");
            try {
                int no = Integer.parseInt(scanner.nextLine());
                if (no == 0) break;
                if (no > 0 && no <= jumlahMenu) {
                    System.out.println("Masukkan harga baru untuk " + daftarMenu[no-1].nama + ": ");
                    double hargaBaru = Double.parseDouble(scanner.nextLine());

                    System.out.println("Anda yakin ingin mengubah harga? (y/n): ");
                    String konfirmasi = scanner.nextLine();

                    if (konfirmasi.equalsIgnoreCase("y")){
                        daftarMenu[no-1].harga = hargaBaru;
                        System.out.println(">> Harga berhasil diubah");
                        break;
                    } else {
                        System.out.println(">> Perubahan dibatalkan");
                        break;
                    }
                } else {
                    System.out.println("Nomor menu tidak valid, coba lagi");
                }
            } catch (Exception e) {
                System.out.println("Input tidak valid");
            }
        }
    }

    static void hapusMenu(Scanner scanner) {
        tampilkanMenuRestoran();
        while (true) { 
            System.out.println("Pilih Nomor Menu yang ingin dihapus (atau '0' untuk batal): ");
            try {
                int no = Integer.parseInt(scanner.nextLine());
                if (no == 0) break;
                if (no > 0 && no <= jumlahMenu) {
                    System.out.println("Anda yakin ingin menghapus " + daftarMenu[no-1].nama + "? (y/n): ");
                    String konfirmasi = scanner.nextLine();

                    if (konfirmasi.equalsIgnoreCase("y")) {
                        for (int i = (no - 1); i < jumlahMenu - 1; i++){
                            daftarMenu[i] = daftarMenu[i + 1];
                        }
                        daftarMenu[jumlahMenu - 1] = null;
                        jumlahMenu--;

                        System.out.println(">> menu berhasil dihapus");
                        break;
                    } else {
                        System.out.println("Penghapusan dibatalkan");
                        break;
                    }
                } else {
                    System.out.println("Nomor menu tidak valid, coba lagi");
                }
            } catch (Exception e) {
                System.out.println("Input tidak valid");
            }
        }
    }
}