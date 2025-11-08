 /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operationBD;
import java.util.List;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import models.Abonne;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.ArrayList;

/**
 *
 * @author HP
 */
public class AbonneOperationBD {
    
    public static boolean ajouterAbonne(Abonne abonne){
            try {
                String sql = "insert into abonne(nom, prenom, numero_telephone) values (?, ?, ?)";
                Connection conn = ConnexionBD.getConnection();
                PreparedStatement pst = conn.prepareStatement(sql);
                pst.setString(1, abonne.getNom());                  
                pst.setString(2, abonne.getPrenom());               
                pst.setString(3, abonne.getNumeroTelephone());     
                int reponse = pst.executeUpdate();
                return reponse > 0;

            } catch (SQLException ex) {
                Logger.getLogger(AbonneOperationBD.class.getName()).log(Level.SEVERE, null, ex);
                ex.printStackTrace();
                return false;
            }
        }

        public static boolean modifierAbonne(Abonne abonne){
            String sql = "update abonne set nom=?, prenom=?, numero_telephone=? where id=?";
            try (Connection conn = ConnexionBD.getConnection(); 
                 PreparedStatement pst = conn.prepareStatement(sql)) { 
                pst.setString(1, abonne.getNom());                  
                pst.setString(2, abonne.getPrenom());               
                pst.setString(3, abonne.getNumeroTelephone());     
                pst.setInt(4, abonne.getId());                     
                int reponse = pst.executeUpdate();
                return reponse > 0;
            } catch (SQLException ex) {
                Logger.getLogger(AbonneOperationBD.class.getName()).log(Level.SEVERE, null, ex);
                ex.printStackTrace();
                return false;
            }
        }
        public static boolean supprimerAbonne(int id){
            String sql = "delete from abonne where id=?";
            try (Connection conn = ConnexionBD.getConnection();
                PreparedStatement pst = conn.prepareStatement(sql)) {
                pst.setInt(1, id);
                int reponse = pst.executeUpdate();
                return reponse > 0;

            } catch (SQLException ex) {
                Logger.getLogger(AbonneOperationBD.class.getName()).log(Level.SEVERE, null, ex);
                ex.printStackTrace();
                return false;
            }
        }
        public static List<Abonne> getListeDesAbonnes(){
            List<Abonne> lesAbonnes = new ArrayList<>();
            String sql = "select * from abonne order by id desc";
            try (Connection conn = ConnexionBD.getConnection();
                 PreparedStatement pst = conn.prepareStatement(sql);
                 ResultSet rs = pst.executeQuery()) {
                while (rs.next()) {
                    Abonne abonne = new Abonne(
                        rs.getString("nom"),           
                        rs.getString("prenom"),         
                        rs.getString("numero_telephone")
                    );
                    lesAbonnes.add(abonne);
                }
            } catch (SQLException ex) {
                Logger.getLogger(AbonneOperationBD.class.getName()).log(Level.SEVERE, null, ex);
                ex.printStackTrace();
            }
            return lesAbonnes;
        }

}
