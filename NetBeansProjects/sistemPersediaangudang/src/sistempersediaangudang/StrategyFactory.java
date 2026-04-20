package sistempersediaangudang;

import java.util.HashMap;
import java.util.Map;

public class StrategyFactory {

    private static Map<String, StokStrategy> strategies = new HashMap<>();

    static {
        strategies.put("masuk", new StokMasuk());
        strategies.put("keluar", new StokKeluar());
        strategies.put("cek", new CekStok());
    }

    public static StokStrategy create(String jenis) {
        return strategies.get(jenis.toLowerCase());
    }
}