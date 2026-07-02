package service;

import entity.Barang;
import repository.BarangRepository;
import utils.Validator;

public class BarangService {

    private final BarangRepository repository = new BarangRepository();

    public void tambahBarang(Barang barang) {

        try {

            Validator.validateBarang(
                    barang.getKodeBarang(),
                    barang.getNamaBarang());

            repository.insert(barang);

            System.out.println("Barang berhasil disimpan.");

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }

    }

}