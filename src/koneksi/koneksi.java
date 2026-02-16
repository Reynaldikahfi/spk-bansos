/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package koneksi;

import java.sql.*;

/**
 *
 * @author rey
 */
public class koneksi {
    private Connection koneksi;
    public Connection connect(){
        try {
            Class.forName("com.mysql.jdbc.Driver");
            System.out.println("Koneksi Berhasil ");
        } catch (ClassNotFoundException ex) {
            System.out.println("koneksi gagal"+ex);
        }
        String url = "jdbc:mysql://localhost:3306/bansos";
        try{
        koneksi = DriverManager.getConnection(url,"root","");
        System.out.println("Berhasil Koneksi Database");
        }catch(SQLException ex){
            System.out.println("Gagal koneksi Database"+ex);
        }
        return koneksi;
    }
}
