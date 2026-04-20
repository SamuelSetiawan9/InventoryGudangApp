package sistempersediaangudang;

public class StokMasuk implements StokStrategy {

    @Override
    public void proses(Gudang gudang, String namaBarang, int jumlah) {
        Barang barang = gudang.getBarang(namaBarang);
        if (barang != null) {
            barang.tambahStok(jumlah);
            System.out.println("Stok berhasil ditambah");
        } else {
            System.out.println("Barang tidak ditemukan");
        }
    }
}