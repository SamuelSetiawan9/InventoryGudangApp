package sistempersediaangudang;

public class CekStok implements StokStrategy {

    @Override
    public void proses(Gudang gudang, String namaBarang, int jumlah) {
        Barang barang = gudang.getBarang(namaBarang);
        if (barang != null) {
            System.out.println("Stok " + namaBarang + " = " + barang.getStok());
        } else {
            System.out.println("Barang tidak ditemukan");
        }
    }
}