package sistempersediaangudang;

import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Gudang gudang = new Gudang();

        // data awal
        gudang.tambahBarang("Laptop", 10);
        gudang.tambahBarang("Mouse", 20);

        System.out.print("Jenis (masuk/keluar/cek): ");
        String jenis = input.nextLine();

        System.out.print("Nama barang: ");
        String nama = input.nextLine();

        int jumlah = 0;
        if (!jenis.equalsIgnoreCase("cek")) {
            System.out.print("Jumlah: ");
            jumlah = input.nextInt();
        }

        StokStrategy strategy = StrategyFactory.create(jenis);

        if (strategy != null) {
            strategy.proses(gudang, nama, jumlah);
        } else {
            System.out.println("Jenis tidak valid");
        }
    }
}