/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package management_apotek_new;

import java.sql.Statement;
import javax.swing.JOptionPane;

/**
 *
 * @author dell
 */
public class Edit {

    Koneksi connect = new Koneksi();

    public void edit(String id, String nama, String harga, String kategori, String jumlah_terjual, String total_pendapatan) {

        try {

            connect.koneksi();
            Statement statement = connect.con.createStatement();

            String sql_nama = "update manajemen_apotek set nama_item='" + nama + "'where kode='" + id + "'";
            String sql_kategori = "update manajemen_apotek set kategori='" + kategori + "'where kode='" + id + "'";
            String sql_harga = "update manajemen_apotek set harga='" + harga + "'where kode='" + id + "'";
            String sql_harga_beli = "update manajemen_apotek set jumlah_terjual='" + jumlah_terjual + "'where kode='" + id + "'";
            String sql_jumlah = "update manajemen_apotek set total_pendapatan='" + total_pendapatan + "'where kode='" + id + "'";

            statement.executeUpdate(sql_nama);
            statement.executeUpdate(sql_harga);
            statement.executeUpdate(sql_kategori);
            statement.executeUpdate(sql_harga_beli);
            statement.executeUpdate(sql_jumlah);
            statement.close();

            JOptionPane.showMessageDialog(null, "Berhasil Diubah");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, ex);
        }
    }

    void edit(String harga) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}
