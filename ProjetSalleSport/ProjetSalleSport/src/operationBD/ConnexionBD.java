/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operationBD;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
 
/**
 *
 * @author HP
 */
public class ConnexionBD {
    public static final String URL="jdbc:mysql://localhost/salle_sport";
    public static final String USER="root";
    public static final String PASSWORD="3Kforlife2004";
    
    public static Connection getConnection(){
        Connection conn=null;
        try {
            conn=DriverManager.getConnection(URL,USER,PASSWORD);
            
        } catch (SQLException ex) {
            Logger.getLogger(ConnexionBD.class.getName()).log(Level.SEVERE, null, ex);
            ex.printStackTrace();
        }
        return conn;
    }
} 
