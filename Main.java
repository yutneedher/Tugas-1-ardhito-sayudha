import java.util.Scanner;

public class Main {
    
    // Array untuk menyimpan daftar menu (tanpa loop, diinisialisasi manual)
    static Menu[] daftarMenu = new Menu[10];
    static int jumlahMenu = 0;
    
    // Array untuk menyimpan pesanan (maksimal 4 menu)
    static String[] pesananNama = new String[4];
    static int[] pesananJumlah = new int[4];
    static double[] pesananHargaSatuan = new double[4];
    static double[] pesananSubtotal = new double[4];
    static int jumlahPesanan = 0;
    
    static Scanner input = new Scanner(System.in);
    
    public static void main(String[] args) {
        
        // Inisialisasi data menu (masing-masing kategori minimal 4 menu)
        // KATEGORI MAKANAN
        tambahMenu(new Menu("Nasi Goreng", 25000, "makanan"));
        tambahMenu(new Menu("Mie Ayam", 20000, "makanan"));
        tambahMenu(new Menu("Ayam Geprek", 22000, "makanan"));
        tambahMenu(new Menu("Sate Ayam", 28000, "makanan"));
        
        // KATEGORI MINUMAN
        tambahMenu(new Menu("Es Teh Manis", 5000, "minuman"));
        tambahMenu(new Menu("Es Jeruk", 7000, "minuman"));
        tambahMenu(new Menu("Kopi Hitam", 8000, "minuman"));
        tambahMenu(new Menu("Jus Alpukat", 12000, "minuman"));
        
        System.out.println("==========================================");
        System.out.println("     SELAMAT DATANG DI RESTO YUDHA    ");
        System.out.println("==========================================");
        
        // 1. Tampilkan daftar menu
        tampilkanMenu();
        
        // 2. Proses pemesanan
        prosesPemesanan();
        
        // 3. Hitung total biaya
        double totalAwal = hitungTotalAwal();
        
        // 4. Hitung diskon dan penawaran
        double diskon = hitungDiskon(totalAwal);
        int minumanGratis = hitungPenawaranMinumanGratis(totalAwal);
        
        // 5. Hitung total setelah diskon
        double setelahDiskon = totalAwal - diskon;
        
        // 6. Hitung pajak 10%
        double pajak = setelahDiskon * 0.10;
        
        // 7. Biaya pelayanan
        double biayaPelayanan = 12000;
        
        // 8. Total akhir
        double totalAkhir = setelahDiskon + pajak + biayaPelayanan;
        
        // 9. Cetak struk
        cetakStruk(totalAwal, diskon, minumanGratis, setelahDiskon, pajak, biayaPelayanan, totalAkhir);
        
        input.close();
    }
      
    // Method untuk menambah menu ke array (tanpa loop)
    static void tambahMenu(Menu menu) {
        if (jumlahMenu == 0) {
            daftarMenu[0] = menu;
        } else if (jumlahMenu == 1) {
            daftarMenu[1] = menu;
        } else if (jumlahMenu == 2) {
            daftarMenu[2] = menu;
        } else if (jumlahMenu == 3) {
            daftarMenu[3] = menu;
        } else if (jumlahMenu == 4) {
            daftarMenu[4] = menu;
        } else if (jumlahMenu == 5) {
            daftarMenu[5] = menu;
        } else if (jumlahMenu == 6) {
            daftarMenu[6] = menu;
        } else if (jumlahMenu == 7) {
            daftarMenu[7] = menu;
        } else if (jumlahMenu == 8) {
            daftarMenu[8] = menu;
        } else if (jumlahMenu == 9) {
            daftarMenu[9] = menu;
        }
        jumlahMenu++;
    }
    
    // Method menampilkan menu (tanpa loop, menggunakan if bersarang)
    static void tampilkanMenu() {
        System.out.println("\n========== DAFTAR MENU RESTORAN ==========");
        System.out.println("\n--- MAKANAN ---");
        
        // Menampilkan menu makanan (manual tanpa loop)
        if (daftarMenu[0] != null && daftarMenu[0].getKategori().equals("makanan")) {
            System.out.println("1. " + daftarMenu[0].getNama() + " - Rp " + (int)daftarMenu[0].getHarga());
        }
        if (daftarMenu[1] != null && daftarMenu[1].getKategori().equals("makanan")) {
            System.out.println("2. " + daftarMenu[1].getNama() + " - Rp " + (int)daftarMenu[1].getHarga());
        }
        if (daftarMenu[2] != null && daftarMenu[2].getKategori().equals("makanan")) {
            System.out.println("3. " + daftarMenu[2].getNama() + " - Rp " + (int)daftarMenu[2].getHarga());
        }
        if (daftarMenu[3] != null && daftarMenu[3].getKategori().equals("makanan")) {
            System.out.println("4. " + daftarMenu[3].getNama() + " - Rp " + (int)daftarMenu[3].getHarga());
        }
        if (daftarMenu[4] != null && daftarMenu[4].getKategori().equals("makanan")) {
            System.out.println("5. " + daftarMenu[4].getNama() + " - Rp " + (int)daftarMenu[4].getHarga());
        }
        
        System.out.println("\n--- MINUMAN ---");
        
        // Menampilkan menu minuman (manual tanpa loop)
        if (daftarMenu[5] != null && daftarMenu[5].getKategori().equals("minuman")) {
            System.out.println("6. " + daftarMenu[5].getNama() + " - Rp " + (int)daftarMenu[5].getHarga());
        }
        if (daftarMenu[6] != null && daftarMenu[6].getKategori().equals("minuman")) {
            System.out.println("7. " + daftarMenu[6].getNama() + " - Rp " + (int)daftarMenu[6].getHarga());
        }
        if (daftarMenu[7] != null && daftarMenu[7].getKategori().equals("minuman")) {
            System.out.println("8. " + daftarMenu[7].getNama() + " - Rp " + (int)daftarMenu[7].getHarga());
        }
        if (daftarMenu[8] != null && daftarMenu[8].getKategori().equals("minuman")) {
            System.out.println("9. " + daftarMenu[8].getNama() + " - Rp " + (int)daftarMenu[8].getHarga());
        }
        if (daftarMenu[9] != null && daftarMenu[9].getKategori().equals("minuman")) {
            System.out.println("10. " + daftarMenu[9].getNama() + " - Rp " + (int)daftarMenu[9].getHarga());
        }
        System.out.println("==========================================");
    }
    
    // Method mencari menu berdasarkan nama (tanpa loop)
    static Menu cariMenu(String namaMenu) {
        // Penggunaan if bersarang untuk mencari tanpa loop
        if (daftarMenu[0] != null && daftarMenu[0].getNama().equalsIgnoreCase(namaMenu)) {
            return daftarMenu[0];
        } else if (daftarMenu[1] != null && daftarMenu[1].getNama().equalsIgnoreCase(namaMenu)) {
            return daftarMenu[1];
        } else if (daftarMenu[2] != null && daftarMenu[2].getNama().equalsIgnoreCase(namaMenu)) {
            return daftarMenu[2];
        } else if (daftarMenu[3] != null && daftarMenu[3].getNama().equalsIgnoreCase(namaMenu)) {
            return daftarMenu[3];
        } else if (daftarMenu[4] != null && daftarMenu[4].getNama().equalsIgnoreCase(namaMenu)) {
            return daftarMenu[4];
        } else if (daftarMenu[5] != null && daftarMenu[5].getNama().equalsIgnoreCase(namaMenu)) {
            return daftarMenu[5];
        } else if (daftarMenu[6] != null && daftarMenu[6].getNama().equalsIgnoreCase(namaMenu)) {
            return daftarMenu[6];
        } else if (daftarMenu[7] != null && daftarMenu[7].getNama().equalsIgnoreCase(namaMenu)) {
            return daftarMenu[7];
        } else if (daftarMenu[8] != null && daftarMenu[8].getNama().equalsIgnoreCase(namaMenu)) {
            return daftarMenu[8];
        } else if (daftarMenu[9] != null && daftarMenu[9].getNama().equalsIgnoreCase(namaMenu)) {
            return daftarMenu[9];
        } else {
            return null;
        }
    }
    
    // Method memproses pemesanan (maksimal 4 menu, tanpa loop)
    static void prosesPemesanan() {
        System.out.println("\n========== PROSES PEMESANAN ==========");
        System.out.println("Maksimal memesan 4 menu.");
        System.out.println("Ketik 'selesai' setelah selesai memesan.\n");
        
        // Pemesanan menu ke-1
        System.out.print("Menu pesanan ke-1 (nama menu): ");
        String nama1 = input.nextLine();
        if (!nama1.equalsIgnoreCase("selesai")) {
            System.out.print("Jumlah " + nama1 + " : ");
            int jml1 = input.nextInt();
            input.nextLine(); // bersihkan buffer
            
            Menu menu1 = cariMenu(nama1);
            if (menu1 != null) {
                pesananNama[0] = menu1.getNama();
                pesananJumlah[0] = jml1;
                pesananHargaSatuan[0] = menu1.getHarga();
                pesananSubtotal[0] = menu1.getHarga() * jml1;
                jumlahPesanan = 1;
            } else {
                System.out.println("Menu tidak ditemukan!");
            }
        } else {
            return;
        }
        
        // Pemesanan menu ke-2
        System.out.print("Menu pesanan ke-2 (nama menu): ");
        String nama2 = input.nextLine();
        if (!nama2.equalsIgnoreCase("selesai")) {
            System.out.print("Jumlah " + nama2 + " : ");
            int jml2 = input.nextInt();
            input.nextLine();
            
            Menu menu2 = cariMenu(nama2);
            if (menu2 != null) {
                pesananNama[1] = menu2.getNama();
                pesananJumlah[1] = jml2;
                pesananHargaSatuan[1] = menu2.getHarga();
                pesananSubtotal[1] = menu2.getHarga() * jml2;
                jumlahPesanan = 2;
            } else {
                System.out.println("Menu tidak ditemukan!");
            }
        } else {
            return;
        }
        
        // Pemesanan menu ke-3
        System.out.print("Menu pesanan ke-3 (nama menu): ");
        String nama3 = input.nextLine();
        if (!nama3.equalsIgnoreCase("selesai")) {
            System.out.print("Jumlah " + nama3 + " : ");
            int jml3 = input.nextInt();
            input.nextLine();
            
            Menu menu3 = cariMenu(nama3);
            if (menu3 != null) {
                pesananNama[2] = menu3.getNama();
                pesananJumlah[2] = jml3;
                pesananHargaSatuan[2] = menu3.getHarga();
                pesananSubtotal[2] = menu3.getHarga() * jml3;
                jumlahPesanan = 3;
            } else {
                System.out.println("Menu tidak ditemukan!");
            }
        } else {
            return;
        }
        
        // Pemesanan menu ke-4
        System.out.print("Menu pesanan ke-4 (nama menu): ");
        String nama4 = input.nextLine();
        if (!nama4.equalsIgnoreCase("selesai")) {
            System.out.print("Jumlah " + nama4 + " : ");
            int jml4 = input.nextInt();
            input.nextLine();
            
            Menu menu4 = cariMenu(nama4);
            if (menu4 != null) {
                pesananNama[3] = menu4.getNama();
                pesananJumlah[3] = jml4;
                pesananHargaSatuan[3] = menu4.getHarga();
                pesananSubtotal[3] = menu4.getHarga() * jml4;
                jumlahPesanan = 4;
            } else {
                System.out.println("Menu tidak ditemukan!");
            }
        }
    }
    
    // Method menghitung total biaya awal (tanpa loop)
    static double hitungTotalAwal() {
        double total = 0;
        
        // Penjumlahan manual tanpa loop
        if (jumlahPesanan >= 1) {
            total = total + pesananSubtotal[0];
        }
        if (jumlahPesanan >= 2) {
            total = total + pesananSubtotal[1];
        }
        if (jumlahPesanan >= 3) {
            total = total + pesananSubtotal[2];
        }
        if (jumlahPesanan >= 4) {
            total = total + pesananSubtotal[3];
        }
        
        return total;
    }
    
    // Method hitung diskon 10% jika total > 100.000 (struktur keputusan)
    static double hitungDiskon(double total) {
        if (total > 100000) {
            double diskon = total * 0.10;
            System.out.println("\n>> Selamat! Anda mendapat diskon 10% sebesar Rp " + (int)diskon);
            return diskon;
        } else {
            return 0;
        }
    }
    
    // Method hitung penawaran beli 1 gratis 1 untuk minuman (struktur keputusan)
    static int hitungPenawaranMinumanGratis(double total) {
        if (total > 50000) {
            // Cari apakah ada pesanan minuman
            int jumlahMinuman = 0;
            String minumanGratisNama = "";
            double hargaMinumanGratis = 0;
            
            // Cek tiap pesanan (manual tanpa loop)
            if (jumlahPesanan >= 1 && cariMenu(pesananNama[0]) != null && 
                cariMenu(pesananNama[0]).getKategori().equals("minuman")) {
                jumlahMinuman++;
                minumanGratisNama = pesananNama[0];
                hargaMinumanGratis = pesananHargaSatuan[0];
            }
            if (jumlahPesanan >= 2 && cariMenu(pesananNama[1]) != null && 
                cariMenu(pesananNama[1]).getKategori().equals("minuman")) {
                jumlahMinuman++;
                if (jumlahMinuman == 1) {
                    minumanGratisNama = pesananNama[1];
                    hargaMinumanGratis = pesananHargaSatuan[1];
                }
            }
            if (jumlahPesanan >= 3 && cariMenu(pesananNama[2]) != null && 
                cariMenu(pesananNama[2]).getKategori().equals("minuman")) {
                jumlahMinuman++;
                if (jumlahMinuman == 1) {
                    minumanGratisNama = pesananNama[2];
                    hargaMinumanGratis = pesananHargaSatuan[2];
                }
            }
            if (jumlahPesanan >= 4 && cariMenu(pesananNama[3]) != null && 
                cariMenu(pesananNama[3]).getKategori().equals("minuman")) {
                jumlahMinuman++;
                if (jumlahMinuman == 1) {
                    minumanGratisNama = pesananNama[3];
                    hargaMinumanGratis = pesananHargaSatuan[3];
                }
            }
            
            if (jumlahMinuman >= 1) {
                System.out.println(">> Selamat! Anda mendapat penawaran beli 1 gratis 1 untuk minuman.");
                System.out.println(">> Anda mendapatkan 1 " + minumanGratisNama + " gratis!");
                // Mengembalikan nilai harga minuman untuk dikurangkan dari total
                return (int)hargaMinumanGratis;
            }
        }
        return 0;
    }
    
    // Method mencetak struk pesanan
    static void cetakStruk(double totalAwal, double diskon, int potonganGratis, 
                           double setelahDiskon, double pajak, double biayaPelayanan, double totalAkhir) {
        
        System.out.println("\n\n========== STRUK PEMBELIAN ==========");
        System.out.println(" RESTO YUDHA ");
        System.out.println("========================================");
        System.out.printf("%-20s %-5s %-10s %-10s\n", "Menu", "Qty", "Harga", "Subtotal");
        System.out.println("========================================");
        
        // Cetak setiap pesanan (manual tanpa loop)
        if (jumlahPesanan >= 1) {
            System.out.printf("%-20s %-5d %-10d %-10d\n", 
                pesananNama[0], pesananJumlah[0], 
                (int)pesananHargaSatuan[0], (int)pesananSubtotal[0]);
        }
        if (jumlahPesanan >= 2) {
            System.out.printf("%-20s %-5d %-10d %-10d\n", 
                pesananNama[1], pesananJumlah[1], 
                (int)pesananHargaSatuan[1], (int)pesananSubtotal[1]);
        }
        if (jumlahPesanan >= 3) {
            System.out.printf("%-20s %-5d %-10d %-10d\n", 
                pesananNama[2], pesananJumlah[2], 
                (int)pesananHargaSatuan[2], (int)pesananSubtotal[2]);
        }
        if (jumlahPesanan >= 4) {
            System.out.printf("%-20s %-5d %-10d %-10d\n", 
                pesananNama[3], pesananJumlah[3], 
                (int)pesananHargaSatuan[3], (int)pesananSubtotal[3]);
        }
        
        System.out.println("========================================");
        System.out.printf("%-35s: Rp %,-12d\n", "Total Pesanan Sebelum Diskon", (int)totalAwal);
        
        // Struktur keputusan untuk menampilkan diskon
        if (diskon > 0) {
            System.out.printf("%-35s: Rp %,-12d\n", "Diskon 10%", (int)diskon);
        } else {
            System.out.printf("%-35s: Rp %,-12d\n", "Diskon 10% (tidak berlaku)", 0);
        }
        
        // Struktur keputusan untuk menampilkan penawaran minuman gratis
        if (potonganGratis > 0) {
            System.out.printf("%-35s: Rp %,-12d\n", "Penawaran Minuman Gratis", (int)potonganGratis);
        } else {
            System.out.printf("%-35s: Rp %,-12d\n", "Penawaran Minuman Gratis (tidak berlaku)", 0);
        }
        
        System.out.printf("%-35s: Rp %,-12d\n", "Total Setelah Diskon/Penawaran", (int)setelahDiskon);
        System.out.printf("%-35s: Rp %,-12d\n", "Pajak 10%", (int)pajak);
        System.out.printf("%-35s: Rp %,-12d\n", "Biaya Pelayanan", (int)biayaPelayanan);
        System.out.println("========================================");
        System.out.printf("%-35s: Rp %,-12d\n", "TOTAL YANG HARUS DIBAYAR", (int)totalAkhir);
        System.out.println("========================================");
        System.out.println("Terima kasih telah berkunjung!");
        System.out.println("========================================\n");
    }
}