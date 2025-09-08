/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tvri_laporan_cuti;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
/**
 *
 * @author LENOVO
 */
public class konek {
public Connection con=null;
public static Statement stm;
public  void Openkonek()
{
    try {
        String url="jdbc:mysql://localhost/tvri_database";
        String user="root";
        String pass="";
        Class.forName("com.mysql.jdbc.Driver");
        con=DriverManager.getConnection(url,user,pass);
        stm=con.createStatement();
        
    } catch (Exception e) {
        System.err.println("Koneksi Gagal");
    }
    
    }
    
}
