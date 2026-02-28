/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package management_apotek_new;

import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;

/**
 *
 * @author LENOVO
 */
public class Koneksi {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here

        Koneksi tesDatabase = new Koneksi();
        tesDatabase.koneksi();
    }
    String status = "Disconnected";
    Connection con = null;

    public void koneksi() {
        try {
            String connectionURL = "jdbc:mysql://localhost/manajemen_apotek";
            String username = "root";
            String password = "";
            Class.forName("com.mysql.jdbc.Driver");
            con = DriverManager.getConnection(connectionURL, username, password);

            status = "Connected";
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Failed to Connect");
            e.printStackTrace();

        }
    }

}

