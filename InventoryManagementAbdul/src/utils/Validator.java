package utils;

public class Validator {

    public static boolean isEmpty(String text) {
        return text == null || text.trim().isEmpty();
    }

    public static void validateBarang(String kode, String nama) throws Exception {
        if (isEmpty(kode)) {
            throw new Exception("Kode barang tidak boleh kosong!");
        }

        if (isEmpty(nama)) {
            throw new Exception("Nama barang tidak boleh kosong!");
        }
    }
}