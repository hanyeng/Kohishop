package App;

import order.Order;
import order.OrderItem;
import currency.IMatauang;
import payment.IChannelPembayaran;

public class Kuitansi {
    private Order order;

    public Kuitansi(Order order) {
        this.order = order;
    }

    //Judul kuitansi di bagian atas
    public void cetakHeader() {
        System.out.println("=".repeat(65));
        System.out.println("                    KUITANSI KOHISOP");
        System.out.println("                   Warung Kopi KohiSop");
        System.out.println("=".repeat(65));
    }

    //Footer Ucapan terima kasih 
    public void cetakFooter() {
        System.out.println("=".repeat(65));
        System.out.println("       Terima kasih dan silakan datang kembali!");
        System.out.println("=".repeat(65));
    }

    // Menampilkan seluruh detail kuitansi
    public void tampilkan() {
        cetakHeader();

        IChannelPembayaran channel = order.getChannelPembayaran();
        IMatauang matauang = order.getMatauang();

        // ===== DAFTAR MINUMAN =====
        if (!order.getItemMinuman().isEmpty()) {
            System.out.println();
            System.out.printf("%-4s %-30s %6s %8s %10s %10s%n",
                    "Kode", "Minuman", "Harga", "Qty", "Subtotal", "Pajak");
            System.out.println("-".repeat(65));

            for (OrderItem item : order.getItemMinuman()) {
                System.out.printf("%-4s %-30s %6d %8d %10.2f %10.2f%n",
                        item.getMenuItem().getKode(),
                        item.getMenuItem().getNama(),
                        item.getMenuItem().getHarga(),
                        item.getKuantitas(),
                        item.getSubtotal(),
                        item.getTotalPajak());
            }
        }

        // ===== DAFTAR MAKANAN =====
        if (!order.getItemMakanan().isEmpty()) {
            System.out.println();
            System.out.printf("%-4s %-30s %6s %8s %10s %10s%n",
                    "Kode", "Makanan", "Harga", "Qty", "Subtotal", "Pajak");
            System.out.println("-".repeat(65));

            for (OrderItem item : order.getItemMakanan()) {
                System.out.printf("%-4s %-30s %6d %8d %10.2f %10.2f%n",
                        item.getMenuItem().getKode(),
                        item.getMenuItem().getNama(),
                        item.getMenuItem().getHarga(),
                        item.getKuantitas(),
                        item.getSubtotal(),
                        item.getTotalPajak());
            }
        }

        System.out.println();
        System.out.println("=".repeat(65));

        // ===== RINGKASAN PEMBAYARAN =====
        double totalIDR        = order.getTotalIDR();
        double totalDenganPajak = order.getTotalDenganPajak();
        double totalAkhir      = order.getTotalAkhir();
        double diskon          = channel.getDiskon() * 100;
        double biayaAdmin      = channel.getBiayaAdmin();

        System.out.printf("%-40s : Rp %10.2f%n", "Total (sebelum pajak)", totalIDR);
        System.out.printf("%-40s : Rp %10.2f%n", "Total (dengan pajak)", totalDenganPajak);
        System.out.printf("%-40s : %s (%.0f%%)%n", "Channel Pembayaran", channel.getNama(), diskon);
        System.out.printf("%-40s : Rp %10.2f%n", "Diskon", totalDenganPajak * channel.getDiskon());
        System.out.printf("%-40s : Rp %10.2f%n", "Biaya Admin", biayaAdmin);
        System.out.println("-".repeat(65));
        System.out.printf("%-40s : Rp %10.2f%n", "Total Akhir (IDR)", totalAkhir);

        // ===== KONVERSI MATA UANG =====
        System.out.println();
        System.out.printf("%-40s : %s%n", "Mata Uang Pembayaran", matauang.getNama());

        // Tampilkan total sebelum pajak dalam mata uang pilihan
        double konversiSebelumPajak = matauang.konversiDariIDR(totalIDR);
        System.out.printf("%-40s : %.4f %s%n",
                "Total sebelum pajak & diskon (" + matauang.getNama() + ")",
                konversiSebelumPajak, matauang.getNama());

        // Tampilkan total akhir dalam mata uang pilihan
        double konversiAkhir = matauang.konversiDariIDR(totalAkhir);
        System.out.printf("%-40s : %.4f %s%n",
                "Total akhir (" + matauang.getNama() + ")",
                konversiAkhir, matauang.getNama());

        System.out.println();
        cetakFooter();
    }
}
