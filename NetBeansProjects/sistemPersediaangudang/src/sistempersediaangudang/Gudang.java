package sistempersediaangudang;

import java.util.HashMap;

public class Gudang {
    private HashMap<String, Barang> dataBarang = new HashMap<>();

    public void tambahBarang(String nama, int stok) {
        dataBarang.put(nama, new Barang(nama, stok));
    }

    public Barang getBarang(String nama) {
        return dataBarang.get(nama);
    }
}