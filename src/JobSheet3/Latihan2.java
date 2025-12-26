package JobSheet3;

import java.sql.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Latihan2 {
    public Latihan2(){
        // Step 1. Registrasi Driver
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // Untuk Driver 
            System.out.println("Koneksi berhasil");
            
            // Step 2. Koneksi ke Data Base
            String url = "jdbc:mysql://localhost/polnep";
            String user = "root";
            String password = "rafirahman43";
            Connection koneksi;
            koneksi = DriverManager.getConnection(url, user, password);
            System.out.println("Berhasil koneksi ke DB");
            
            // Step 3.  Create Statement
            Statement perintah;
            perintah = koneksi.createStatement();
            
            // Step 4       
            ResultSet rs;
            System.out.println("Data Sebelum ");
            rs = perintah.executeQuery("select * from mahasiswa");
            while (rs.next()) {    
            System.out.println(rs.getString(1)+" "
                              +rs.getString(2)+" "
                              +rs.getString(3)+" "
                              +rs.getString(4));
            }
            perintah.executeUpdate("update mahasiswa set nama = 'setyo' where nim ='120'");
            System.out.println("\nData setelah update");
            rs=perintah.executeQuery("Select * from mahasiswa");
            while (rs.next()) {    
            System.out.println(rs.getString(1)+" "
                              +rs.getString(2)+" "
                              +rs.getString(3)+" "
                              +rs.getString(4));
            }  
            // Step 5. Tutup
            koneksi.close();
            
        } catch (ClassNotFoundException e) {
            System.out.println("Driver tidak ditemukan");
        } catch (SQLException e){
            System.out.println("DB tidak berhasil konek / SQL error");
        }
        
    }
    public static void main(String[] args) {
        new Latihan2();
    }
}
