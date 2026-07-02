package repository;

import database.DatabaseConnection;
import entity.Barang;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

public class BarangRepository implements CrudRepository<Barang>{

    @Override
    public void insert(Barang barang){

        try{

            Connection conn = DatabaseConnection.getConnection();

            String sql="INSERT INTO barang(kode_barang,nama_barang,stok,harga,supplier_id) VALUES(?,?,?,?,?)";

            PreparedStatement ps=conn.prepareStatement(sql);

            ps.setString(1,barang.getKodeBarang());
            ps.setString(2,barang.getNamaBarang());
            ps.setInt(3,barang.getStok());
            ps.setDouble(4,barang.getHarga());
            ps.setInt(5,barang.getSupplierId());

            ps.executeUpdate();

        }catch(SQLException e){

            System.out.println(e.getMessage());

        }

    }

    @Override
    public void update(Barang data){}

    @Override
    public void delete(int id){}

    @Override
    public Barang getById(int id){ return null; }

    @Override
    public List<Barang> getAll(){ return null; }

}