/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operationBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import models.Souscription;

/**
 *
 * @author HP
 */
public class SouscriptionOperationBD {
    public static boolean souscrireAbonne(Souscription souscription){
         String sql="insert into souscription(id_abonne,id_abonnement) values(?,?)";
        try(Connection conn=ConnexionBD.getConnection();
            PreparedStatement pst=conn.prepareStatement(sql)){
            pst.setInt(1,souscription.getIdAbonne());
            pst.setInt(2,souscription.getIdAbonnement());
            int reponse=pst.executeUpdate();
            return reponse>0;
           
        } catch (SQLException ex) {
            Logger.getLogger(SouscriptionOperationBD.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
    }
    
    public static boolean supprimerSouscription(int id){
            String sql = "delete from souscription where id=?";

            try (Connection conn = ConnexionBD.getConnection(); 
                 PreparedStatement pst = conn.prepareStatement(sql)) { 
                
                pst.setInt(1, id);
                int reponse = pst.executeUpdate();
                return reponse > 0; 

            } catch (SQLException ex) {
                
                Logger.getLogger(SouscriptionOperationBD.class.getName()).log(Level.SEVERE, null, ex);
                ex.printStackTrace();
                return false; 
            }
        }
}
