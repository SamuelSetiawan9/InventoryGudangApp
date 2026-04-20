package sistempersediaangudang;

public interface StokStrategy {
    void proses(Gudang gudang, String namaBarang, int jumlah);
}