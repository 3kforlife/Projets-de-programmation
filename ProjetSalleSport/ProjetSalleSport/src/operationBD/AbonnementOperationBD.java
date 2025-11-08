/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operationBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import models.Abonnement;
/**
 *
 * @author HP
 */
public class AbonnementOperationBD {
    
    public static boolean AjouterAbonnement(Abonnement abonnement){
         String sql="insert into abonnement(libelle,duree_mois,prix_mensuel) values(?,?,?)";
        try(Connection conn=ConnexionBD.getConnection();
            PreparedStatement pst=conn.prepareStatement(sql)){
            pst.setString(1,abonnement.getLibelle());
            pst.setInt(2,abonnement.getDureeMois());
            pst.setString(3,abonnement.getPrixMensuel());
            int reponse=pst.executeUpdate();
            return reponse>0;
           
        } catch (SQLException ex) {
            Logger.getLogger(AbonnementOperationBD.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
    }
    
     public static boolean modifierAbonnement(Abonnement abonnement){
            String sql = "update abonnement set libelle=?, duree_mois=?, prix_mensuel=? where id=?";

            try (Connection conn = ConnexionBD.getConnection(); 
                 PreparedStatement pst = conn.prepareStatement(sql)) { 

                
                pst.setString(1,abonnement.getLibelle());                  
                pst.setInt(2, abonnement.getDureeMois());              
                pst.setString(3, abonnement.getPrixMensuel());     
                pst.setInt(4, abonnement.getId());                    

                
                int reponse = pst.executeUpdate();
                return reponse > 0; 

            } catch (SQLException ex) {
                
                Logger.getLogger(AbonnementOperationBD.class.getName()).log(Level.SEVERE, null, ex);
                ex.printStackTrace();
                return false; 
            }
        }

        
        public static boolean supprimerAbonnement(int id){
            String sql = "delete from abonnement where id=?";

            try (Connection conn = ConnexionBD.getConnection(); 
                 PreparedStatement pst = conn.prepareStatement(sql)) { 
                
                pst.setInt(1, id);
                int reponse = pst.executeUpdate();
                return reponse > 0; 

            } catch (SQLException ex) {
                
                Logger.getLogger(AbonnementOperationBD.class.getName()).log(Level.SEVERE, null, ex);
                ex.printStackTrace();
                return false; 
            }
        }

        
        public static List<Abonnement> getListeDesAbonnes(){
            List<Abonnement> lesAbonnements = new ArrayList<>(); 
            String sql = "select * from abonnement order by id desc"; 

            try (Connection conn = ConnexionBD.getConnection(); 
                 PreparedStatement pst = conn.prepareStatement(sql); 
                 ResultSet rs = pst.executeQuery()) { 

                
                while (rs.next()) {
                    Abonnement abonnement = new Abonnement(
                        rs.getString("libelle"),            
                        rs.getInt("duree_mois"),         
                        rs.getString("prix_mensuel")
                        
                    );
                    lesAbonnements.add(abonnement); 
                }
            } catch (SQLException ex) {
                Logger.getLogger(AbonnementOperationBD.class.getName()).log(Level.SEVERE, null, ex);
                ex.printStackTrace();
            }

            return lesAbonnements; 
        }
    
}
