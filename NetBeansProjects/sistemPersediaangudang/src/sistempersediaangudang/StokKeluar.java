package sistempersediaangudang;

public class StokKeluar implements StokStrategy {

    @Override
    public void proses(Gudang gudang, String namaBarang, int jumlah) {
        Barang barang = gudang.getBarang(namaBarang);
        if (barang != null) {
            if (barang.getStok() >= jumlah) {
                barang.kurangiStok(jumlah);
                System.out.println("Stok berhasil dikurangi");
            } else {
                System.out.println("Stok tidak cukup");
            }
        } else {
            System.out.println("Barang tidak ditemukan");
        }
    }
}