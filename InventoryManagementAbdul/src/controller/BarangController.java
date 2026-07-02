package controller;

import entity.Barang;
import service.BarangService;

public class BarangController {

    private final BarangService service = new BarangService();

    public void simpanBarang(Barang barang){

        service.tambahBarang(barang);

    }

}