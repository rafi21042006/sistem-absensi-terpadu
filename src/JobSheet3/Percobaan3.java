package JobSheet3;

import java.sql.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Percobaan3 {
    public Percobaan3(){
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
            rs = perintah.executeQuery("select * from prodi");
            while (rs.next()) {    
               System.out.println(rs.getString(1)+" "+rs.getString(2));
}
               // proses delete
            perintah.executeUpdate("delete from prodi where id='17'");
            System.out.println("\nData setelah dihapus");
            rs=perintah.executeQuery("Select * from prodi");
            while (rs.next()) {    
               System.out.println(rs.getString(1)+" "+rs.getString(2));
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
        new Percobaan3();
    }
}
