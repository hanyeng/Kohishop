package App;

import menu.*;
import order.*;
import payment.*;
import currency.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class KohiSopApp {

    private List<Minuman> menuMinuman;
    private List<Makanan> menuMakanan;
    private Scanner scanner;

    public KohiSopApp() {
        scanner = new Scanner(System.in);
        inisialisasiMenu();
    }

    // ===================== INISIALISASI MENU =====================

    private void inisialisasiMenu() {
        menuMinuman = new ArrayList<>();
        menuMinuman.add(new Minuman("A1", "Caffe Latte", 46));
        menuMinuman.add(new Minuman("A2", "Cappuccino", 46));
        menuMinuman.add(new Minuman("E1", "Caffe Americano", 37));
        menuMinuman.add(new Minuman("E2", "Caffe Mocha", 55));
        menuMinuman.add(new Minuman("E3", "Caramel Macchiato", 59));
        menuMinuman.add(new Minuman("E4", "Asian Dolce Latte", 55));
        menuMinuman.add(new Minuman("E5", "Double Shots Iced Shaken Espresso", 50));
        menuMinuman.add(new Minuman("B1", "Freshly Brewed Coffee", 23));
        menuMinuman.add(new Minuman("B2", "Vanilla Sweet Cream Cold Brew", 50));
        menuMinuman.add(new Minuman("B3", "Cold Brew", 44));

        menuMakanan = new ArrayList<>();
        menuMakanan.add(new Makanan("M1", "Petemania Pizza", 112));
        menuMakanan.add(new Makanan("M2", "Mie Rebus Super Mario", 35));
        menuMakanan.add(new Makanan("M3", "Ayam Bakar Goreng Rebus Spesial", 72));
        menuMakanan.add(new Makanan("M4", "Soto Kambing Iga Guling", 124));
        menuMakanan.add(new Makanan("S1", "Singkong Bakar A La Carte", 37));
        menuMakanan.add(new Makanan("S2", "Ubi Cilembu Bakar Arang", 58));
        menuMakanan.add(new Makanan("S3", "Tempe Mendoan", 18));
        menuMakanan.add(new Makanan("S4", "Tahu Bakso Extra Telur", 28));
    }

    // ===================== TAMPILKAN MENU =====================

    public void tampilkanMenu() {
        System.out.println("=".repeat(55));
        System.out.println("              MENU KOHISOP");
        System.out.println("=".repeat(55));

        System.out.printf("%-4s %-38s %s%n", "Kode", "Menu Minuman", "Harga (Rp)");
        System.out.println("-".repeat(55));
        for (Minuman m : menuMinuman) {
            System.out.printf("%-4s %-38s %d%n",
                    m.getKode(), m.getNama(), m.getHarga());
        }

        System.out.println();
        System.out.printf("%-4s %-38s %s%n", "Kode", "Menu Makanan", "Harga (Rp)");
        System.out.println("-".repeat(55));
        for (Makanan m : menuMakanan) {
            System.out.printf("%-4s %-38s %d%n",
                    m.getKode(), m.getNama(), m.getHarga());
        }
        System.out.println("=".repeat(55));
        System.out.println("Ketik 'CC' untuk membatalkan pesanan");
        System.out.println("=".repeat(55));
    }

    // ===================== CARI MENU BERDASARKAN KODE =====================

    private MenuItem cariMenuByKode(String kode) {
        for (Minuman m : menuMinuman) {
            if (m.getKode().equalsIgnoreCase(kode)) return m;
        }
        for (Makanan m : menuMakanan) {
            if (m.getKode().equalsIgnoreCase(kode)) return m;
        }
        return null;
    }

    // ===================== TAMPILKAN PESANAN SAAT INI =====================

    private void tampilkanPesananSaatIni(Order order) {
        if (order.getItemMinuman().isEmpty() && order.getItemMakanan().isEmpty()) {
            return;
        }

        System.out.println("\n--- Pesanan Saat Ini ---");

        if (!order.getItemMinuman().isEmpty()) {
            System.out.printf("%-4s %-38s %s%n", "Kode", "Minuman", "Kuantitas");
            System.out.println("-".repeat(50));
            for (OrderItem item : order.getItemMinuman()) {
                System.out.printf("%-4s %-38s %d%n",
                        item.getMenuItem().getKode(),
                        item.getMenuItem().getNama(),
                        item.getKuantitas());
            }
        }

        if (!order.getItemMakanan().isEmpty()) {
            System.out.printf("%-4s %-38s %s%n", "Kode", "Makanan", "Kuantitas");
            System.out.println("-".repeat(50));
            for (OrderItem item : order.getItemMakanan()) {
                System.out.printf("%-4s %-38s %d%n",
                        item.getMenuItem().getKode(),
                        item.getMenuItem().getNama(),
                        item.getKuantitas());
            }
        }
        System.out.println();
    }

    // ===================== INPUT PESANAN =====================

    public Order inputPesanan() {
        Order order = new Order();
        int jumlahMinumanDipesan = 0;
        int jumlahMakananDipesan = 0;
        final int MAX_JENIS = 5;
        final int MAX_QTY_MINUMAN = 3;
        final int MAX_QTY_MAKANAN = 2;

        tampilkanMenu();

        while (true) {
            // Cek apakah sudah mencapai batas maksimal kedua kategori
            if (jumlahMinumanDipesan >= MAX_JENIS && jumlahMakananDipesan >= MAX_JENIS) {
                System.out.println("Batas maksimal pesanan tercapai (5 jenis minuman & 5 jenis makanan).");
                break;
            }

            System.out.print("\nMasukkan kode menu (atau 'CC' untuk batal, Enter untuk selesai): ");
            String input = scanner.nextLine().trim().toUpperCase();

            // Batal pesanan
            if (input.equals("CC")) {
                order.batalkan();
                System.exit(0);
            }

            // Selesai input
            if (input.isEmpty()) {
                if (order.isEmpty()) {
                    System.out.println("Belum ada pesanan! Silakan masukkan setidaknya satu menu.");
                    continue;
                }
                break;
            }

            // Cari menu
            MenuItem menu = cariMenuByKode(input);
            if (menu == null) {
                System.out.println("[ERROR] Kode menu tidak valid! Silakan masukkan kode yang benar.");
                continue;
            }

            // Cek apakah menu sudah dipesan sebelumnya
            boolean sudahAda = false;
            List<OrderItem> listTarget = (menu instanceof Minuman)
                    ? order.getItemMinuman()
                    : order.getItemMakanan();

            for (OrderItem item : listTarget) {
                if (item.getMenuItem().getKode().equals(menu.getKode())) {
                    sudahAda = true;
                    break;
                }
            }

            if (sudahAda) {
                System.out.println("[ERROR] Menu " + menu.getNama() + " sudah ada dalam pesanan!");
                continue;
            }

            // Cek batas jenis per kategori
            if (menu instanceof Minuman && jumlahMinumanDipesan >= MAX_JENIS) {
                System.out.println("[ERROR] Batas maksimal 5 jenis minuman sudah tercapai!");
                continue;
            }
            if (menu instanceof Makanan && jumlahMakananDipesan >= MAX_JENIS) {
                System.out.println("[ERROR] Batas maksimal 5 jenis makanan sudah tercapai!");
                continue;
            }

            // Input kuantitas
            int maxQty = (menu instanceof Minuman) ? MAX_QTY_MINUMAN : MAX_QTY_MAKANAN;
            int kuantitas = inputKuantitas(menu, maxQty, order);

            if (kuantitas == 0) {
                System.out.println("Pesanan " + menu.getNama() + " dilewati.");
                continue;
            }

            // Tambah ke order
            order.tambahItem(new OrderItem(menu, kuantitas));
            if (menu instanceof Minuman) jumlahMinumanDipesan++;
            else jumlahMakananDipesan++;

            System.out.println("✓ " + menu.getNama() + " x" + kuantitas + " berhasil ditambahkan.");
        }

        return order;
    }

    // ===================== INPUT KUANTITAS =====================

    private int inputKuantitas(MenuItem menu, int maxQty, Order order) {
        tampilkanPesananSaatIni(order);

        while (true) {
            System.out.printf("Masukkan kuantitas untuk '%s' (1-%d, 0/S=skip): ",
                    menu.getNama(), maxQty);
            String input = scanner.nextLine().trim().toUpperCase();

            // CC = batal semua
            if (input.equals("CC")) {
                order.batalkan();
                System.exit(0);
            }

            // Skip
            if (input.equals("S") || input.equals("0")) {
                return 0;
            }

            // Default (enter kosong) = 1
            if (input.isEmpty()) {
                return 1;
            }

            // Parse angka
            try {
                int qty = Integer.parseInt(input);
                if (qty < 0 || qty > maxQty) {
                    System.out.println("[ERROR] Kuantitas harus antara 1 sampai " + maxQty + "!");
                } else {
                    return qty;
                }
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] Input tidak valid! Masukkan angka 1-" + maxQty + " atau 'S' untuk skip.");
            }
        }
    }

    // ===================== PILIH CHANNEL PEMBAYARAN =====================

    public IChannelPembayaran pilihChannel() {
        System.out.println("\n" + "=".repeat(55));
        System.out.println("         PILIH CHANNEL PEMBAYARAN");
        System.out.println("=".repeat(55));
        System.out.println("1. Tunai      - Diskon: 0%,  Admin: 0 IDR");
        System.out.println("2. QRIS       - Diskon: 5%,  Admin: 0 IDR");
        System.out.println("3. eMoney     - Diskon: 7%,  Admin: 20 IDR");
        System.out.println("=".repeat(55));

        while (true) {
            System.out.print("Pilih channel (1/2/3): ");
            String input = scanner.nextLine().trim();

            switch (input) {
                case "1":
                    System.out.println("✓ Channel pembayaran: Tunai");
                    return new Tunai();

                case "2":
                    return inputSaldoQris();

                case "3":
                    return inputSaldoEmoney();

                default:
                    System.out.println("[ERROR] Pilihan tidak valid! Masukkan 1, 2, atau 3.");
            }
        }
    }

    private IChannelPembayaran inputSaldoQris() {
        while (true) {
            System.out.print("Masukkan saldo QRIS Anda (IDR): ");
            try {
                double saldo = Double.parseDouble(scanner.nextLine().trim());
                if (saldo < 0) {
                    System.out.println("[ERROR] Saldo tidak boleh negatif!");
                    continue;
                }
                System.out.println("✓ Channel pembayaran: QRIS (Saldo: " + saldo + " IDR)");
                return new Qris(saldo);
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] Input tidak valid! Masukkan angka.");
            }
        }
    }

    private IChannelPembayaran inputSaldoEmoney() {
        while (true) {
            System.out.print("Masukkan saldo eMoney Anda (IDR): ");
            try {
                double saldo = Double.parseDouble(scanner.nextLine().trim());
                if (saldo < 0) {
                    System.out.println("[ERROR] Saldo tidak boleh negatif!");
                    continue;
                }
                System.out.println("✓ Channel pembayaran: eMoney (Saldo: " + saldo + " IDR)");
                return new EMoney(saldo);
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] Input tidak valid! Masukkan angka.");
            }
        }
    }

    // ===================== VALIDASI SALDO =====================

    private boolean validasiSaldo(IChannelPembayaran channel, double totalAkhir) {
        if (channel instanceof Qris) {
            Qris qris = (Qris) channel;
            if (!qris.isSaldoCukup(totalAkhir)) {
                System.out.printf("[ERROR] Saldo QRIS tidak cukup! Saldo: %.2f IDR, Tagihan: %.2f IDR%n",
                        qris.getSaldo(), totalAkhir);
                return false;
            }
        } else if (channel instanceof EMoney) {
            EMoney emoney = (EMoney) channel;
            if (!emoney.isSaldoCukup(totalAkhir)) {
                System.out.printf("[ERROR] Saldo eMoney tidak cukup! Saldo: %.2f IDR, Tagihan: %.2f IDR%n",
                        emoney.getSaldo(), totalAkhir);
                return false;
            }
        }
        return true;
    }

    // ===================== PILIH MATA UANG =====================

    public IMatauang pilihMatauang() {
        System.out.println("\n" + "=".repeat(55));
        System.out.println("           PILIH MATA UANG PEMBAYARAN");
        System.out.println("=".repeat(55));
        System.out.println("1. IDR  - 1 IDR   = 1 IDR");
        System.out.println("2. USD  - 1 USD   = 15 IDR");
        System.out.println("3. MYR  - 1 MYR   = 4 IDR");
        System.out.println("4. EUR  - 1 EUR   = 14 IDR");
        System.out.println("5. JPY  - 10 JPY  = 1 IDR");
        System.out.println("=".repeat(55));

        while (true) {
            System.out.print("Pilih mata uang (1-5): ");
            String input = scanner.nextLine().trim();

            switch (input) {
                case "1": System.out.println("✓ Mata uang: IDR"); return new IDR();
                case "2": System.out.println("✓ Mata uang: USD"); return new USD();
                case "3": System.out.println("✓ Mata uang: MYR"); return new MYR();
                case "4": System.out.println("✓ Mata uang: EUR"); return new EUR();
                case "5": System.out.println("✓ Mata uang: JPY"); return new JPY();
                default:
                    System.out.println("[ERROR] Pilihan tidak valid! Masukkan angka 1-5.");
            }
        }
    }

    // ===================== MAIN =====================

    public static void main(String[] args) {
        KohiSopApp app = new KohiSopApp();

        System.out.println("=".repeat(55));
        System.out.println("       SELAMAT DATANG DI KOHISOP!");
        System.out.println("=".repeat(55));

        // 1. Input pesanan
        Order order = app.inputPesanan();

        // 2. Pilih channel pembayaran
        IChannelPembayaran channel = app.pilihChannel();
        order.setChannelPembayaran(channel);

        // 3. Validasi saldo (jika QRIS atau eMoney)
        double totalAkhir = order.getTotalAkhir();
        boolean saldoCukup = app.validasiSaldo(channel, totalAkhir);

        while (!saldoCukup) {
            System.out.println("Silakan pilih channel pembayaran lain atau isi saldo Anda.");
            channel = app.pilihChannel();
            order.setChannelPembayaran(channel);
            totalAkhir = order.getTotalAkhir();
            saldoCukup = app.validasiSaldo(channel, totalAkhir);
        }

        // 4. Pilih mata uang
        IMatauang matauang = app.pilihMatauang();
        order.setMatauang(matauang);

        // 5. Cetak kuitansi
        Kuitansi kuitansi = new Kuitansi(order);
        kuitansi.tampilkan();
    }
}