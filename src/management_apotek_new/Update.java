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
public class Update {

    Koneksi connect = new Koneksi();

    public void update(String id, String harga) {

        try {

            connect.koneksi();
            Statement statement = connect.con.createStatement();

            String sql_harga = "update manajemen_apotek set harga='" + harga + "'where kode='" + id + "'";

            statement.executeUpdate(sql_harga);
            statement.close();

            JOptionPane.showMessageDialog(null, "Berhasil Diubah");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, ex);
        }
    }

    void update(String harga) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}
