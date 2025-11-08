/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package JframeForm;
import operationBD.ConnexionBD;
import java.sql.Connection;
import javax.swing.JOptionPane;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.table.DefaultTableModel;
import models.Abonne;
import operationBD.AbonneOperationBD;
import models.Abonnement;
import models.Souscription;
import operationBD.AbonnementOperationBD;
import operationBD.SouscriptionOperationBD;
/**
 *
 * @author HP
 */
public class Dashboard extends javax.swing.JFrame {
    

    Connection conn;
    PreparedStatement pst;
    ResultSet rs;
    private DefaultTableModel model;
    private int indexLigne;

    /**
     * Creates new form Dashboard
     */
    public Dashboard() {
        initComponents();
        conn=ConnexionBD.getConnection();
        chargerAbonneId();
        miseAjourTableauAbonne();
        chargerAbonnementId();
        miseAjourTableauAbonnement();
        miseAjourTableauSouscription();
        afficherStatistiques();
    }
    
    
    //====================Methodes sur les Abonnes===============================================================
    
public boolean isEmptyAbonne(){
    if(txtPrenomAbonne.getText().isEmpty()){
        JOptionPane.showMessageDialog(this, "Le nom de l'abonné n'est pas renseigné");
        return false;
    }
    if(txtNomAbonne.getText().isEmpty()){
        JOptionPane.showMessageDialog(this, "Le prenom de l'abonné n'est pas renseigné");
        return false;
    }
    if(txtNumeroTelephoneAbonne.getText().isEmpty()){
        JOptionPane.showMessageDialog(this, "Le numero de telephone de l'abonné n'est pas renseigné");
        return false;
    }
    return true;
}


public void clearAbonne(){
    txtIdAbonne.setText(null);  
    txtPrenomAbonne.setText(null);
    txtNomAbonne.setText(null);
    txtNumeroTelephoneAbonne.setText(null);
}

public void chargerAbonneId(){
    try {
        pst = conn.prepareStatement("select id from abonne order by id desc");
        rs = pst.executeQuery();
        selectionIdAbonne.removeAllItems();
        while(rs.next()){
            selectionIdAbonne.addItem(rs.getString(1));
        }
    } catch (SQLException ex) {
        Logger.getLogger(Dashboard.class.getName()).log(Level.SEVERE, null, ex);
    }
}

// Méthode pour mettre à jour le tableau des abonnés
public void miseAjourTableauAbonne() {
    try {
        // Prépare la requête SQL pour récupérer tous les abonnés
        pst = conn.prepareStatement("SELECT * FROM abonne order  by id desc");
        rs = pst.executeQuery();
        
        // Récupère le modèle de tableau actuel
        DefaultTableModel df = (DefaultTableModel) tableauAbonne.getModel();
        
        // Réinitialise le tableau en effaçant toutes les lignes existantes
        df.setRowCount(0);

        // Parcourt tous les résultats et ajoute les abonnés au tableau
        while (rs.next()) {
            // Crée un nouvel objet Abonne avec les données de la base
            Abonne abonne = new Abonne(
                rs.getInt("id"),
                rs.getString("nom"),
                rs.getString("prenom"),
                rs.getDate("date_inscription"),
                rs.getString("numero_telephone"),
                rs.getString("statut_souscription")
            );

            // Ajoute une nouvelle ligne dans le tableau avec les données de l'abonné
            df.addRow(new Object[]{
                abonne.getId(),
                abonne.getNom(),
                abonne.getPrenom(),
                abonne.getDateInscription(),
                abonne.getNumeroTelephone(),
                abonne.getStatutSouscription()
            });
        }
    } catch (SQLException ex) {
        // En cas d'erreur SQL, affiche un message dans les logs
        Logger.getLogger(Dashboard.class.getName()).log(Level.SEVERE, "Erreur lors du chargement des abonnés", ex);
    }
}

public void afficherNomAbonne() {
    Object selectedObject = selectionIdAbonne.getSelectedItem();
    if (selectedObject != null) {
        try {
            int selectedId = Integer.parseInt(selectedObject.toString()); 
            if (conn == null) {
                return;
            }
            try (PreparedStatement pst = conn.prepareStatement("SELECT nom FROM Abonne WHERE id = ?")) {
                pst.setInt(1, selectedId);
                ResultSet rs = pst.executeQuery();
                
                if (rs.next()) {
                    String nom = rs.getString("nom");
                    txtAbonne.setText(nom);
                } else {
                    txtAbonne.setText("");
                }
            }
        } catch (NumberFormatException e) {
            txtAbonne.setText("");
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Erreur lors de la récupération du nom", "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    } else {
        txtAbonne.setText("");
    }  
}



    
    
    
    
    
    //===================Methodes sur les abonnements==========================================================
    
    public boolean isEmptyAbonnement(){
        if(txtLibelleAbonnement.getText().isEmpty()){
            JOptionPane.showMessageDialog(this, "Le libellé de l'abonnement n'est pas renseigné");
            return false;
        }
        if(txtDureeAbonnement.getText().isEmpty()){
            JOptionPane.showMessageDialog(this, "La durée de l'abonnement n'est pas renseigné");
            return false;
        }
        if(txtPrixMensuelAbonnement.getText().isEmpty()){
            JOptionPane.showMessageDialog(this, "Le prix Mensuel de l'abonnement n'est pas renseigné");
            return false;
        }
        return true;
    }
    
    public void clearAbonnement(){
        txtIdAbonnement.setText(null);
        txtLibelleAbonnement.setText(null);
        txtDureeAbonnement.setText(null);
        txtPrixMensuelAbonnement.setText(null);
    }
    
     public void chargerAbonnementId(){
        try {
            pst=conn.prepareStatement("select id from abonnement order by id desc");
            rs=pst.executeQuery();
            selectionIdAbonnement.removeAllItems();
            while(rs.next()){
               selectionIdAbonnement.addItem(rs.getString(1));
            }
        } catch (SQLException ex) {
            Logger.getLogger(Dashboard.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
     
    public void miseAjourTableauAbonnement(){
        try {
            pst=conn.prepareStatement("select * from abonnement order by id desc");
            rs=pst.executeQuery();
            DefaultTableModel df=(DefaultTableModel) tableauAbonnement.getModel();
            df.setRowCount(0);
            while(rs.next()){
                Abonnement abonnement=new Abonnement(
                        rs.getInt("id"),
                        rs.getString("libelle"),
                        rs.getInt("duree_mois"),
                        rs.getString("prix_mensuel")
                );
                
                df.addRow(new Object[]{
                    abonnement.getId(),
                    abonnement.getLibelle(),
                    abonnement.getDureeMois(),
                    abonnement.getPrixMensuel()
                });
            }
            
        } catch (SQLException ex) {
            Logger.getLogger(Dashboard.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    
    public void afficherNomAbonnement() {
    Object selectedObject = selectionIdAbonnement.getSelectedItem();
    if (selectedObject != null) {
        try {
            int selectedId = Integer.parseInt(selectedObject.toString()); 
            if (conn == null) {
                return;
            }
            try (PreparedStatement pst = conn.prepareStatement("SELECT libelle FROM Abonnement WHERE id = ?")) {
                pst.setInt(1, selectedId);
                ResultSet rs = pst.executeQuery();
                
                if (rs.next()) {
                    String nom = rs.getString("libelle");
                    txtLibelle.setText(nom);
                } else {
                    txtLibelle.setText("");
                }
            }
        } catch (NumberFormatException e) {
            txtLibelle.setText("");
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Erreur lors de la récupération du libelle", "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }
 }
 

    
    
//===================Methodes pour Souscription========================
    
    
    public void miseAjourTableauSouscription(){
        try {
            pst=conn.prepareStatement("select * from souscription order by id ");
            rs=pst.executeQuery();
            DefaultTableModel df=(DefaultTableModel) tableauSouscription.getModel();
            df.setRowCount(0);
            while(rs.next()){
                Souscription souscription=new Souscription( 
                        rs.getInt("id"),
                        rs.getInt("id_abonne"),
                        rs.getInt("id_abonnement"),
                        rs.getDate("date_debut"),
                        rs.getDate("date_fin")
                        
                );
                
                df.addRow(new Object[]{
                    souscription.getId(),
                    souscription.getIdAbonne(),
                    souscription.getIdAbonnement(),
                    souscription.getDateDebut(),
                    souscription.getDateFin()
                   
                });
            }
            
        } catch (SQLException ex) {
            Logger.getLogger(Dashboard.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    
    //======================Methodes pour satistiques=========================================
    
    public void afficherStatistiques() {
    try {
        String queryActifs = "SELECT COUNT(*) AS total_actifs FROM Souscription WHERE date_fin >= CURDATE();";
        try (PreparedStatement pst = conn.prepareStatement(queryActifs);
             ResultSet rs = pst.executeQuery()) {
            if (rs.next()) {
                int totalActifs = rs.getInt("total_actifs");
                abonneActifs.setText("Abonnés actifs : " + totalActifs);
            }
        }
        String queryChiffreAffaires = "SELECT SUM(A.prix_mensuel) AS chiffre_affaires " +
                                      "FROM Souscription S " +
                                      "JOIN Abonnement A ON S.id_abonnement = A.id " +
                                      "WHERE S.date_fin >= CURDATE();";
        try (PreparedStatement pst = conn.prepareStatement(queryChiffreAffaires);
             ResultSet rs = pst.executeQuery()) {
            if (rs.next()) {
                double chiffreAffaire = rs.getDouble("chiffre_affaires");
                this.chiffreAffaires.setText("CA mensuel : " + chiffreAffaire + " FCFA");
            }
        }

    } catch (SQLException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(null, "Erreur lors du chargement des statistiques", "Erreur", JOptionPane.ERROR_MESSAGE);
    }
}

    
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        boutonActifOuInactif = new javax.swing.ButtonGroup();
        panelPrincipale = new javax.swing.JPanel();
        panelTitre = new javax.swing.JPanel();
        labelTitre = new javax.swing.JLabel();
        btnLogout = new javax.swing.JButton();
        corpsPrincipal = new javax.swing.JTabbedPane();
        panelAbonne = new javax.swing.JPanel();
        panelFormulaireAbonne = new javax.swing.JPanel();
        txtPrenomAbonne = new javax.swing.JTextField();
        txtNomAbonne = new javax.swing.JTextField();
        txtNumeroTelephoneAbonne = new javax.swing.JTextField();
        labelNomAbonne = new javax.swing.JLabel();
        labelPrenomAbonne = new javax.swing.JLabel();
        labelNumTelephoneAbonne = new javax.swing.JLabel();
        libIdAbonne = new javax.swing.JLabel();
        txtIdAbonne = new javax.swing.JTextField();
        panelOperationAbonne = new javax.swing.JPanel();
        panelRechercheAbonne = new javax.swing.JPanel();
        labelRechercheAbonne = new javax.swing.JLabel();
        txtRechercheAbonne = new javax.swing.JTextField();
        btnRechercheAbonne = new javax.swing.JButton();
        btnActualiserAbonne = new javax.swing.JButton();
        panelTableauAbonne = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tableauAbonne = new javax.swing.JTable();
        panelBoutonsAbonne = new javax.swing.JPanel();
        btnAjouterAbonne = new javax.swing.JButton();
        btnModifierAbonne = new javax.swing.JButton();
        btnSupprimerAbonne = new javax.swing.JButton();
        btnAnnulerAbonne = new javax.swing.JButton();
        panelAbonnement = new javax.swing.JPanel();
        panelFormulaireAbonnement = new javax.swing.JPanel();
        txtDureeAbonnement = new javax.swing.JTextField();
        txtLibelleAbonnement = new javax.swing.JTextField();
        txtPrixMensuelAbonnement = new javax.swing.JTextField();
        labelLibelleAbonnement = new javax.swing.JLabel();
        labelDureeAbonnement = new javax.swing.JLabel();
        labelPrixMensuelAbonnement = new javax.swing.JLabel();
        libIdAbonnement = new javax.swing.JLabel();
        txtIdAbonnement = new javax.swing.JTextField();
        panelOperationAbonnement = new javax.swing.JPanel();
        panelRechercheAbonnement = new javax.swing.JPanel();
        labelRechercheAbonnement = new javax.swing.JLabel();
        txtRechercheAbonnement = new javax.swing.JTextField();
        btnRechercherAbonnement = new javax.swing.JButton();
        btnActualiserAbonnement = new javax.swing.JButton();
        PanelTableauAbonnement = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tableauAbonnement = new javax.swing.JTable();
        panelBoutonsAbonnement = new javax.swing.JPanel();
        btnAjouterAbonnement = new javax.swing.JButton();
        btnModifierAbonnement = new javax.swing.JButton();
        btnSupprimerAbonnement = new javax.swing.JButton();
        btnAnnulerAbonnement = new javax.swing.JButton();
        panelSouscription = new javax.swing.JPanel();
        panelFormulaireSouscription = new javax.swing.JPanel();
        panelIdAbonneAbonnement = new javax.swing.JPanel();
        labelIdAbonne = new javax.swing.JLabel();
        labelIdAbonnement = new javax.swing.JLabel();
        selectionIdAbonne = new javax.swing.JComboBox<>();
        selectionIdAbonnement = new javax.swing.JComboBox<>();
        labelAbonne = new javax.swing.JLabel();
        labelLibelle = new javax.swing.JLabel();
        txtAbonne = new javax.swing.JTextField();
        txtLibelle = new javax.swing.JTextField();
        panelOperationSouscription = new javax.swing.JPanel();
        panelRechercheSouscription = new javax.swing.JPanel();
        labelRechercheSouscription = new javax.swing.JLabel();
        txtRechercheSouscription = new javax.swing.JTextField();
        btnRechercherSouscription = new javax.swing.JButton();
        btnActualiserSouscription = new javax.swing.JButton();
        panelTableauSouscription = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tableauSouscription = new javax.swing.JTable();
        panelBoutonsSouscription = new javax.swing.JPanel();
        btnSouscrireAbonne = new javax.swing.JButton();
        btnSupprimerSouscription = new javax.swing.JButton();
        panelStatistique = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        abonneActifs = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        chiffreAffaires = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        panelPrincipale.setBackground(new java.awt.Color(118, 174, 229));

        panelTitre.setBackground(new java.awt.Color(204, 204, 204));
        panelTitre.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED));
        panelTitre.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        labelTitre.setFont(new java.awt.Font("Jokerman", 1, 26)); // NOI18N
        labelTitre.setText("SYSTÈME DE GESTION DES ABONNÉS ET ABONNEMNETS");
        panelTitre.add(labelTitre, new org.netbeans.lib.awtextra.AbsoluteConstraints(8, 8, -1, 33));

        btnLogout.setBackground(new java.awt.Color(255, 51, 51));
        btnLogout.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btnLogout.setText("Logout");
        btnLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLogoutActionPerformed(evt);
            }
        });
        panelTitre.add(btnLogout, new org.netbeans.lib.awtextra.AbsoluteConstraints(840, 10, 111, 30));

        corpsPrincipal.setBackground(new java.awt.Color(255, 0, 255));
        corpsPrincipal.setFont(new java.awt.Font("Times New Roman", 1, 20)); // NOI18N

        panelAbonne.setBackground(new java.awt.Color(135, 186, 238));
        panelAbonne.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        panelFormulaireAbonne.setBackground(new java.awt.Color(180, 193, 193));
        panelFormulaireAbonne.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 153, 153), 4, true));

        txtNumeroTelephoneAbonne.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N

        labelNomAbonne.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        labelNomAbonne.setText("Nom");

        labelPrenomAbonne.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        labelPrenomAbonne.setText("Prenom");

        labelNumTelephoneAbonne.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        labelNumTelephoneAbonne.setText("Numero de telephone");

        libIdAbonne.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        libIdAbonne.setText("ID abonné");

        txtIdAbonne.setEditable(false);
        txtIdAbonne.setBackground(new java.awt.Color(153, 153, 153));

        javax.swing.GroupLayout panelFormulaireAbonneLayout = new javax.swing.GroupLayout(panelFormulaireAbonne);
        panelFormulaireAbonne.setLayout(panelFormulaireAbonneLayout);
        panelFormulaireAbonneLayout.setHorizontalGroup(
            panelFormulaireAbonneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelFormulaireAbonneLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelFormulaireAbonneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelFormulaireAbonneLayout.createSequentialGroup()
                        .addComponent(labelNomAbonne)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(txtNomAbonne, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelFormulaireAbonneLayout.createSequentialGroup()
                        .addComponent(labelPrenomAbonne)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(txtPrenomAbonne, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelFormulaireAbonneLayout.createSequentialGroup()
                        .addComponent(labelNumTelephoneAbonne)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtNumeroTelephoneAbonne, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(panelFormulaireAbonneLayout.createSequentialGroup()
                        .addComponent(libIdAbonne)
                        .addGap(85, 85, 85)
                        .addComponent(txtIdAbonne)))
                .addContainerGap())
        );
        panelFormulaireAbonneLayout.setVerticalGroup(
            panelFormulaireAbonneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelFormulaireAbonneLayout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(panelFormulaireAbonneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(libIdAbonne)
                    .addComponent(txtIdAbonne, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(40, 40, 40)
                .addGroup(panelFormulaireAbonneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNomAbonne, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(labelNomAbonne))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 63, Short.MAX_VALUE)
                .addGroup(panelFormulaireAbonneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtPrenomAbonne, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(labelPrenomAbonne))
                .addGap(62, 62, 62)
                .addGroup(panelFormulaireAbonneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNumeroTelephoneAbonne, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(labelNumTelephoneAbonne))
                .addGap(101, 101, 101))
        );

        panelAbonne.add(panelFormulaireAbonne, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 6, 298, 436));

        panelOperationAbonne.setBackground(new java.awt.Color(180, 193, 193));
        panelOperationAbonne.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 153, 153), 4, true));

        panelRechercheAbonne.setBackground(new java.awt.Color(255, 255, 255));
        panelRechercheAbonne.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 153, 153), 4, true));

        labelRechercheAbonne.setBackground(new java.awt.Color(255, 255, 255));
        labelRechercheAbonne.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        labelRechercheAbonne.setText("Recherche");

        btnRechercheAbonne.setBackground(new java.awt.Color(0, 204, 51));
        btnRechercheAbonne.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        btnRechercheAbonne.setText("Rechercher");
        btnRechercheAbonne.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRechercheAbonneActionPerformed(evt);
            }
        });

        btnActualiserAbonne.setBackground(new java.awt.Color(255, 0, 255));
        btnActualiserAbonne.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        btnActualiserAbonne.setText("Actualiser");
        btnActualiserAbonne.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualiserAbonneActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelRechercheAbonneLayout = new javax.swing.GroupLayout(panelRechercheAbonne);
        panelRechercheAbonne.setLayout(panelRechercheAbonneLayout);
        panelRechercheAbonneLayout.setHorizontalGroup(
            panelRechercheAbonneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelRechercheAbonneLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(labelRechercheAbonne, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtRechercheAbonne, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnRechercheAbonne)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 60, Short.MAX_VALUE)
                .addComponent(btnActualiserAbonne)
                .addGap(28, 28, 28))
        );
        panelRechercheAbonneLayout.setVerticalGroup(
            panelRechercheAbonneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelRechercheAbonneLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelRechercheAbonneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(labelRechercheAbonne, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnActualiserAbonne)
                    .addComponent(txtRechercheAbonne, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnRechercheAbonne))
                .addContainerGap())
        );

        panelTableauAbonne.setBackground(new java.awt.Color(153, 255, 204));
        panelTableauAbonne.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 153, 153), 4, true));

        tableauAbonne.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Nom", "Prenom", "Date d'inscription", "Numero de telephone", "Statut de souscription"
            }
        ));
        tableauAbonne.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableauAbonneMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tableauAbonne);

        javax.swing.GroupLayout panelTableauAbonneLayout = new javax.swing.GroupLayout(panelTableauAbonne);
        panelTableauAbonne.setLayout(panelTableauAbonneLayout);
        panelTableauAbonneLayout.setHorizontalGroup(
            panelTableauAbonneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING)
        );
        panelTableauAbonneLayout.setVerticalGroup(
            panelTableauAbonneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 267, Short.MAX_VALUE)
        );

        panelBoutonsAbonne.setBackground(new java.awt.Color(255, 255, 255));
        panelBoutonsAbonne.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 153, 153), 4, true));

        btnAjouterAbonne.setBackground(new java.awt.Color(255, 255, 51));
        btnAjouterAbonne.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        btnAjouterAbonne.setText("Ajouter");
        btnAjouterAbonne.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAjouterAbonneActionPerformed(evt);
            }
        });

        btnModifierAbonne.setBackground(new java.awt.Color(51, 51, 255));
        btnModifierAbonne.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        btnModifierAbonne.setText("Modifier");
        btnModifierAbonne.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModifierAbonneActionPerformed(evt);
            }
        });

        btnSupprimerAbonne.setBackground(new java.awt.Color(255, 51, 51));
        btnSupprimerAbonne.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        btnSupprimerAbonne.setText("Supprimer");
        btnSupprimerAbonne.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSupprimerAbonneActionPerformed(evt);
            }
        });

        btnAnnulerAbonne.setBackground(new java.awt.Color(255, 153, 51));
        btnAnnulerAbonne.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        btnAnnulerAbonne.setText("Anuuler");
        btnAnnulerAbonne.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAnnulerAbonneActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelBoutonsAbonneLayout = new javax.swing.GroupLayout(panelBoutonsAbonne);
        panelBoutonsAbonne.setLayout(panelBoutonsAbonneLayout);
        panelBoutonsAbonneLayout.setHorizontalGroup(
            panelBoutonsAbonneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBoutonsAbonneLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnAjouterAbonne)
                .addGap(74, 74, 74)
                .addComponent(btnModifierAbonne)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnSupprimerAbonne)
                .addGap(75, 75, 75)
                .addComponent(btnAnnulerAbonne)
                .addGap(16, 16, 16))
        );
        panelBoutonsAbonneLayout.setVerticalGroup(
            panelBoutonsAbonneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBoutonsAbonneLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelBoutonsAbonneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnSupprimerAbonne, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(panelBoutonsAbonneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btnAjouterAbonne, javax.swing.GroupLayout.DEFAULT_SIZE, 34, Short.MAX_VALUE)
                        .addComponent(btnModifierAbonne, javax.swing.GroupLayout.DEFAULT_SIZE, 34, Short.MAX_VALUE))
                    .addComponent(btnAnnulerAbonne, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        javax.swing.GroupLayout panelOperationAbonneLayout = new javax.swing.GroupLayout(panelOperationAbonne);
        panelOperationAbonne.setLayout(panelOperationAbonneLayout);
        panelOperationAbonneLayout.setHorizontalGroup(
            panelOperationAbonneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelOperationAbonneLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelOperationAbonneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(panelRechercheAbonne, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(panelTableauAbonne, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(panelBoutonsAbonne, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        panelOperationAbonneLayout.setVerticalGroup(
            panelOperationAbonneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelOperationAbonneLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(panelRechercheAbonne, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(panelTableauAbonne, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(panelBoutonsAbonne, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12))
        );

        panelAbonne.add(panelOperationAbonne, new org.netbeans.lib.awtextra.AbsoluteConstraints(316, 6, 650, 436));

        corpsPrincipal.addTab("Abonné", panelAbonne);

        panelAbonnement.setBackground(new java.awt.Color(135, 186, 238));
        panelAbonnement.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        panelFormulaireAbonnement.setBackground(new java.awt.Color(180, 193, 193));
        panelFormulaireAbonnement.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 153, 153), 4, true));

        txtPrixMensuelAbonnement.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N

        labelLibelleAbonnement.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        labelLibelleAbonnement.setText("Libellé");

        labelDureeAbonnement.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        labelDureeAbonnement.setText("Durée(mois)");

        labelPrixMensuelAbonnement.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        labelPrixMensuelAbonnement.setText("Prix Mensuel");

        libIdAbonnement.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        libIdAbonnement.setText("ID abonnement");

        txtIdAbonnement.setEditable(false);
        txtIdAbonnement.setBackground(new java.awt.Color(153, 153, 153));

        javax.swing.GroupLayout panelFormulaireAbonnementLayout = new javax.swing.GroupLayout(panelFormulaireAbonnement);
        panelFormulaireAbonnement.setLayout(panelFormulaireAbonnementLayout);
        panelFormulaireAbonnementLayout.setHorizontalGroup(
            panelFormulaireAbonnementLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelFormulaireAbonnementLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelFormulaireAbonnementLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelFormulaireAbonnementLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(txtLibelleAbonnement, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelFormulaireAbonnementLayout.createSequentialGroup()
                        .addComponent(libIdAbonnement)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(txtIdAbonnement, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelFormulaireAbonnementLayout.createSequentialGroup()
                        .addGroup(panelFormulaireAbonnementLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelFormulaireAbonnementLayout.createSequentialGroup()
                                .addComponent(labelPrixMensuelAbonnement)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtPrixMensuelAbonnement, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(panelFormulaireAbonnementLayout.createSequentialGroup()
                                .addComponent(labelDureeAbonnement)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(txtDureeAbonnement, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(labelLibelleAbonnement))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        panelFormulaireAbonnementLayout.setVerticalGroup(
            panelFormulaireAbonnementLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelFormulaireAbonnementLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(panelFormulaireAbonnementLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(libIdAbonnement)
                    .addComponent(txtIdAbonnement, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(44, 44, 44)
                .addGroup(panelFormulaireAbonnementLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(labelLibelleAbonnement)
                    .addComponent(txtLibelleAbonnement, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(panelFormulaireAbonnementLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(labelDureeAbonnement)
                    .addComponent(txtDureeAbonnement, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(69, 69, 69)
                .addGroup(panelFormulaireAbonnementLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(labelPrixMensuelAbonnement)
                    .addComponent(txtPrixMensuelAbonnement, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(80, 80, 80))
        );

        panelAbonnement.add(panelFormulaireAbonnement, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 6, -1, 436));

        panelOperationAbonnement.setBackground(new java.awt.Color(180, 193, 193));
        panelOperationAbonnement.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 153, 153), 4, true));

        panelRechercheAbonnement.setBackground(new java.awt.Color(255, 255, 255));
        panelRechercheAbonnement.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 153, 153), 4, true));

        labelRechercheAbonnement.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        labelRechercheAbonnement.setText("Recherche");

        btnRechercherAbonnement.setBackground(new java.awt.Color(0, 204, 51));
        btnRechercherAbonnement.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        btnRechercherAbonnement.setText("Rechercher");
        btnRechercherAbonnement.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRechercherAbonnementActionPerformed(evt);
            }
        });

        btnActualiserAbonnement.setBackground(new java.awt.Color(255, 0, 255));
        btnActualiserAbonnement.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        btnActualiserAbonnement.setText("Actualiser");
        btnActualiserAbonnement.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualiserAbonnementActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelRechercheAbonnementLayout = new javax.swing.GroupLayout(panelRechercheAbonnement);
        panelRechercheAbonnement.setLayout(panelRechercheAbonnementLayout);
        panelRechercheAbonnementLayout.setHorizontalGroup(
            panelRechercheAbonnementLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelRechercheAbonnementLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(labelRechercheAbonnement, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtRechercheAbonnement, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnRechercherAbonnement)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnActualiserAbonnement)
                .addGap(28, 28, 28))
        );
        panelRechercheAbonnementLayout.setVerticalGroup(
            panelRechercheAbonnementLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelRechercheAbonnementLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelRechercheAbonnementLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(labelRechercheAbonnement, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnActualiserAbonnement)
                    .addComponent(txtRechercheAbonnement, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnRechercherAbonnement))
                .addContainerGap())
        );

        PanelTableauAbonnement.setBackground(new java.awt.Color(153, 255, 204));
        PanelTableauAbonnement.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 153, 153), 4, true));

        tableauAbonnement.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "ID", "Libellé de l'offre", "Durée(mois)", "Prix Mensuel"
            }
        ));
        tableauAbonnement.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableauAbonnementMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tableauAbonnement);

        javax.swing.GroupLayout PanelTableauAbonnementLayout = new javax.swing.GroupLayout(PanelTableauAbonnement);
        PanelTableauAbonnement.setLayout(PanelTableauAbonnementLayout);
        PanelTableauAbonnementLayout.setHorizontalGroup(
            PanelTableauAbonnementLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 678, Short.MAX_VALUE)
        );
        PanelTableauAbonnementLayout.setVerticalGroup(
            PanelTableauAbonnementLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 267, Short.MAX_VALUE)
        );

        panelBoutonsAbonnement.setBackground(new java.awt.Color(255, 255, 255));
        panelBoutonsAbonnement.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 153, 153), 4, true));

        btnAjouterAbonnement.setBackground(new java.awt.Color(255, 255, 51));
        btnAjouterAbonnement.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        btnAjouterAbonnement.setText("Ajouter");
        btnAjouterAbonnement.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAjouterAbonnementActionPerformed(evt);
            }
        });

        btnModifierAbonnement.setBackground(new java.awt.Color(51, 51, 255));
        btnModifierAbonnement.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        btnModifierAbonnement.setText("Modifier");
        btnModifierAbonnement.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModifierAbonnementActionPerformed(evt);
            }
        });

        btnSupprimerAbonnement.setBackground(new java.awt.Color(255, 51, 51));
        btnSupprimerAbonnement.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        btnSupprimerAbonnement.setText("Supprimer");
        btnSupprimerAbonnement.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSupprimerAbonnementActionPerformed(evt);
            }
        });

        btnAnnulerAbonnement.setBackground(new java.awt.Color(255, 153, 51));
        btnAnnulerAbonnement.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        btnAnnulerAbonnement.setText("Anuuler");
        btnAnnulerAbonnement.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAnnulerAbonnementActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelBoutonsAbonnementLayout = new javax.swing.GroupLayout(panelBoutonsAbonnement);
        panelBoutonsAbonnement.setLayout(panelBoutonsAbonnementLayout);
        panelBoutonsAbonnementLayout.setHorizontalGroup(
            panelBoutonsAbonnementLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBoutonsAbonnementLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnAjouterAbonnement)
                .addGap(101, 101, 101)
                .addComponent(btnModifierAbonnement)
                .addGap(85, 85, 85)
                .addComponent(btnSupprimerAbonnement)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnAnnulerAbonnement)
                .addContainerGap())
        );
        panelBoutonsAbonnementLayout.setVerticalGroup(
            panelBoutonsAbonnementLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBoutonsAbonnementLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelBoutonsAbonnementLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAjouterAbonnement, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnModifierAbonnement, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnSupprimerAbonnement, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnAnnulerAbonnement, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        javax.swing.GroupLayout panelOperationAbonnementLayout = new javax.swing.GroupLayout(panelOperationAbonnement);
        panelOperationAbonnement.setLayout(panelOperationAbonnementLayout);
        panelOperationAbonnementLayout.setHorizontalGroup(
            panelOperationAbonnementLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelOperationAbonnementLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelOperationAbonnementLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(panelRechercheAbonnement, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(PanelTableauAbonnement, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(panelBoutonsAbonnement, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        panelOperationAbonnementLayout.setVerticalGroup(
            panelOperationAbonnementLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelOperationAbonnementLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(panelRechercheAbonnement, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(PanelTableauAbonnement, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(panelBoutonsAbonnement, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12))
        );

        panelAbonnement.add(panelOperationAbonnement, new org.netbeans.lib.awtextra.AbsoluteConstraints(257, 6, -1, 436));

        corpsPrincipal.addTab("Abonnement", panelAbonnement);

        panelSouscription.setBackground(new java.awt.Color(135, 186, 238));
        panelSouscription.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        panelFormulaireSouscription.setBackground(new java.awt.Color(180, 193, 193));
        panelFormulaireSouscription.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 153, 153), 4, true));

        labelIdAbonne.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        labelIdAbonne.setText("ID Abonné");

        labelIdAbonnement.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        labelIdAbonnement.setText("ID Abonnement");

        selectionIdAbonne.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        selectionIdAbonne.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        selectionIdAbonne.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                selectionIdAbonneActionPerformed(evt);
            }
        });

        selectionIdAbonnement.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        selectionIdAbonnement.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        selectionIdAbonnement.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                selectionIdAbonnementActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelIdAbonneAbonnementLayout = new javax.swing.GroupLayout(panelIdAbonneAbonnement);
        panelIdAbonneAbonnement.setLayout(panelIdAbonneAbonnementLayout);
        panelIdAbonneAbonnementLayout.setHorizontalGroup(
            panelIdAbonneAbonnementLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelIdAbonneAbonnementLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelIdAbonneAbonnementLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(labelIdAbonnement)
                    .addComponent(labelIdAbonne, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 72, Short.MAX_VALUE)
                .addGroup(panelIdAbonneAbonnementLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(selectionIdAbonne, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(selectionIdAbonnement, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(89, 89, 89))
        );
        panelIdAbonneAbonnementLayout.setVerticalGroup(
            panelIdAbonneAbonnementLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelIdAbonneAbonnementLayout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(panelIdAbonneAbonnementLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(labelIdAbonne)
                    .addComponent(selectionIdAbonne, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 28, Short.MAX_VALUE)
                .addGroup(panelIdAbonneAbonnementLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(labelIdAbonnement)
                    .addComponent(selectionIdAbonnement, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(24, 24, 24))
        );

        labelAbonne.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        labelAbonne.setText("Nom de l'abonné");

        labelLibelle.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        labelLibelle.setText("Libellé de l'offre");

        txtAbonne.setEditable(false);
        txtAbonne.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        txtAbonne.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtAbonneActionPerformed(evt);
            }
        });

        txtLibelle.setEditable(false);
        txtLibelle.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N

        javax.swing.GroupLayout panelFormulaireSouscriptionLayout = new javax.swing.GroupLayout(panelFormulaireSouscription);
        panelFormulaireSouscription.setLayout(panelFormulaireSouscriptionLayout);
        panelFormulaireSouscriptionLayout.setHorizontalGroup(
            panelFormulaireSouscriptionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelFormulaireSouscriptionLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelFormulaireSouscriptionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(panelIdAbonneAbonnement, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(panelFormulaireSouscriptionLayout.createSequentialGroup()
                        .addGroup(panelFormulaireSouscriptionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(labelLibelle)
                            .addComponent(labelAbonne))
                        .addGap(79, 79, 79)
                        .addGroup(panelFormulaireSouscriptionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtLibelle, javax.swing.GroupLayout.DEFAULT_SIZE, 153, Short.MAX_VALUE)
                            .addComponent(txtAbonne))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        panelFormulaireSouscriptionLayout.setVerticalGroup(
            panelFormulaireSouscriptionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelFormulaireSouscriptionLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(panelIdAbonneAbonnement, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(63, 63, 63)
                .addGroup(panelFormulaireSouscriptionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(labelAbonne)
                    .addComponent(txtAbonne, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(72, 72, 72)
                .addGroup(panelFormulaireSouscriptionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(labelLibelle)
                    .addComponent(txtLibelle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        panelSouscription.add(panelFormulaireSouscription, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 6, -1, 436));

        panelOperationSouscription.setBackground(new java.awt.Color(180, 193, 193));
        panelOperationSouscription.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 153, 153), 4, true));

        panelRechercheSouscription.setBackground(new java.awt.Color(255, 255, 255));
        panelRechercheSouscription.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 153, 153), 4, true));

        labelRechercheSouscription.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        labelRechercheSouscription.setText("Recherche");

        btnRechercherSouscription.setBackground(new java.awt.Color(0, 204, 51));
        btnRechercherSouscription.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        btnRechercherSouscription.setText("Rechercher");
        btnRechercherSouscription.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRechercherSouscriptionActionPerformed(evt);
            }
        });

        btnActualiserSouscription.setBackground(new java.awt.Color(255, 0, 255));
        btnActualiserSouscription.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        btnActualiserSouscription.setText("Actualiser");
        btnActualiserSouscription.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualiserSouscriptionActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelRechercheSouscriptionLayout = new javax.swing.GroupLayout(panelRechercheSouscription);
        panelRechercheSouscription.setLayout(panelRechercheSouscriptionLayout);
        panelRechercheSouscriptionLayout.setHorizontalGroup(
            panelRechercheSouscriptionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelRechercheSouscriptionLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(labelRechercheSouscription, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtRechercheSouscription, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnRechercherSouscription)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnActualiserSouscription)
                .addGap(28, 28, 28))
        );
        panelRechercheSouscriptionLayout.setVerticalGroup(
            panelRechercheSouscriptionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelRechercheSouscriptionLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelRechercheSouscriptionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(labelRechercheSouscription, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnActualiserSouscription)
                    .addComponent(txtRechercheSouscription, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnRechercherSouscription))
                .addContainerGap())
        );

        panelTableauSouscription.setBackground(new java.awt.Color(153, 255, 204));
        panelTableauSouscription.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 153, 153), 4, true));

        tableauSouscription.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "ID", "ID Abonné", "ID Abonnement", "Date début", "Date fin"
            }
        ));
        tableauSouscription.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableauSouscriptionMouseClicked(evt);
            }
        });
        jScrollPane3.setViewportView(tableauSouscription);

        javax.swing.GroupLayout panelTableauSouscriptionLayout = new javax.swing.GroupLayout(panelTableauSouscription);
        panelTableauSouscription.setLayout(panelTableauSouscriptionLayout);
        panelTableauSouscriptionLayout.setHorizontalGroup(
            panelTableauSouscriptionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane3, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 555, Short.MAX_VALUE)
        );
        panelTableauSouscriptionLayout.setVerticalGroup(
            panelTableauSouscriptionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 267, Short.MAX_VALUE)
        );

        panelBoutonsSouscription.setBackground(new java.awt.Color(255, 255, 255));

        btnSouscrireAbonne.setBackground(new java.awt.Color(255, 255, 51));
        btnSouscrireAbonne.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        btnSouscrireAbonne.setText("Soucrire");
        btnSouscrireAbonne.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSouscrireAbonneActionPerformed(evt);
            }
        });

        btnSupprimerSouscription.setBackground(new java.awt.Color(255, 51, 51));
        btnSupprimerSouscription.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        btnSupprimerSouscription.setText("Supprimer");
        btnSupprimerSouscription.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSupprimerSouscriptionActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelBoutonsSouscriptionLayout = new javax.swing.GroupLayout(panelBoutonsSouscription);
        panelBoutonsSouscription.setLayout(panelBoutonsSouscriptionLayout);
        panelBoutonsSouscriptionLayout.setHorizontalGroup(
            panelBoutonsSouscriptionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBoutonsSouscriptionLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnSouscrireAbonne)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnSupprimerSouscription)
                .addContainerGap())
        );
        panelBoutonsSouscriptionLayout.setVerticalGroup(
            panelBoutonsSouscriptionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelBoutonsSouscriptionLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelBoutonsSouscriptionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnSouscrireAbonne, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 34, Short.MAX_VALUE)
                    .addComponent(btnSupprimerSouscription, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        javax.swing.GroupLayout panelOperationSouscriptionLayout = new javax.swing.GroupLayout(panelOperationSouscription);
        panelOperationSouscription.setLayout(panelOperationSouscriptionLayout);
        panelOperationSouscriptionLayout.setHorizontalGroup(
            panelOperationSouscriptionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelOperationSouscriptionLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelOperationSouscriptionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(panelRechercheSouscription, javax.swing.GroupLayout.PREFERRED_SIZE, 563, Short.MAX_VALUE)
                    .addComponent(panelTableauSouscription, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(panelBoutonsSouscription, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        panelOperationSouscriptionLayout.setVerticalGroup(
            panelOperationSouscriptionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelOperationSouscriptionLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(panelRechercheSouscription, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(panelTableauSouscription, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(panelBoutonsSouscription, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12))
        );

        panelSouscription.add(panelOperationSouscription, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 6, -1, 436));

        corpsPrincipal.addTab("Souscription", panelSouscription);

        panelStatistique.setBackground(new java.awt.Color(135, 186, 238));
        panelStatistique.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel3.setBackground(new java.awt.Color(234, 229, 205));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(236, 236, 204));

        abonneActifs.setFont(new java.awt.Font("Times New Roman", 1, 48)); // NOI18N
        abonneActifs.setText("jLabel1");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(44, 44, 44)
                .addComponent(abonneActifs)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addComponent(abonneActifs)
                .addContainerGap(40, Short.MAX_VALUE))
        );

        jPanel3.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 940, 130));

        jPanel2.setBackground(new java.awt.Color(236, 236, 204));

        chiffreAffaires.setFont(new java.awt.Font("Times New Roman", 1, 48)); // NOI18N
        chiffreAffaires.setText("jLabel1");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(50, 50, 50)
                .addComponent(chiffreAffaires)
                .addContainerGap(733, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(chiffreAffaires)
                .addContainerGap(38, Short.MAX_VALUE))
        );

        jPanel3.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(4, 232, 940, -1));

        panelStatistique.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 40, 940, -1));

        corpsPrincipal.addTab("Statistiques", panelStatistique);

        javax.swing.GroupLayout panelPrincipaleLayout = new javax.swing.GroupLayout(panelPrincipale);
        panelPrincipale.setLayout(panelPrincipaleLayout);
        panelPrincipaleLayout.setHorizontalGroup(
            panelPrincipaleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(corpsPrincipal)
            .addGroup(panelPrincipaleLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(panelTitre, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        panelPrincipaleLayout.setVerticalGroup(
            panelPrincipaleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelPrincipaleLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(panelTitre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(corpsPrincipal, javax.swing.GroupLayout.PREFERRED_SIZE, 489, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(panelPrincipale, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelPrincipale, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnAjouterAbonneActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAjouterAbonneActionPerformed
        // TODO add your handling code here:
        if(isEmptyAbonne()){ 
            String nomAbonne = txtNomAbonne.getText();
            String prenomAbonne = txtPrenomAbonne.getText();
            String numTelephoneAbonne = txtNumeroTelephoneAbonne.getText();
            Abonne abonne = new Abonne(nomAbonne, prenomAbonne, numTelephoneAbonne);
            boolean resultat = AbonneOperationBD.ajouterAbonne(abonne);
            if (resultat) {
                JOptionPane.showMessageDialog(null, "Abonné ajouté avec succès !");
            } else {
                JOptionPane.showMessageDialog(null, "Erreur lors de l'ajout de l'abonné.");
            }
            clearAbonne();
            miseAjourTableauAbonne();
            chargerAbonneId();
        }

    }//GEN-LAST:event_btnAjouterAbonneActionPerformed

    private void btnAjouterAbonnementActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAjouterAbonnementActionPerformed
        // TODO add your handling code here:
        if(isEmptyAbonnement()){
            String libelleAbonnement=txtLibelleAbonnement.getText();
            int dureeAbonnement=Integer.parseInt(txtDureeAbonnement.getText());
            String prixMensuelAbonnement=txtPrixMensuelAbonnement.getText();
            Abonnement abonnement=new Abonnement(libelleAbonnement,dureeAbonnement,prixMensuelAbonnement);
            boolean resultat=AbonnementOperationBD.AjouterAbonnement(abonnement); 
            if(resultat){
                JOptionPane.showMessageDialog(null, "Abonnement ajouté avec succès !");
                clearAbonnement();
                miseAjourTableauAbonnement();
                chargerAbonnementId();
            }else{
                JOptionPane.showMessageDialog(null, "Erreur lors de l'ajout de l'abonnement.");
            }
            
            
            
        }
    }//GEN-LAST:event_btnAjouterAbonnementActionPerformed

    private void tableauAbonneMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableauAbonneMouseClicked
        // TODO add your handling code here:
        model = (DefaultTableModel) tableauAbonne.getModel();
        indexLigne = tableauAbonne.getSelectedRow();
        txtIdAbonne.setText(model.getValueAt(indexLigne, 0).toString());  
        txtNomAbonne.setText(model.getValueAt(indexLigne, 1).toString()); 
        txtPrenomAbonne.setText(model.getValueAt(indexLigne, 2).toString()); 
        txtNumeroTelephoneAbonne.setText(model.getValueAt(indexLigne, 4).toString());
    }//GEN-LAST:event_tableauAbonneMouseClicked

    private void btnSupprimerAbonneActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSupprimerAbonneActionPerformed
        // TODO add your handling code here:
        if(isEmptyAbonne()){
            int selectedRow = tableauAbonne.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(null, "Veuillez sélectionner un abonné à supprimer.", "Erreur", JOptionPane.ERROR_MESSAGE);
                return;
            }
            int idAbonne = (int) tableauAbonne.getValueAt(selectedRow, 0);
            int yesOrNo = JOptionPane.showConfirmDialog(null, "Vous êtes sûr de vouloir supprimer ?", "Abonné supprimé", JOptionPane.OK_CANCEL_OPTION, 0);
            if (yesOrNo == JOptionPane.OK_OPTION) {
                boolean resultat = AbonneOperationBD.supprimerAbonne(idAbonne);
                if (resultat) {
                    model = (DefaultTableModel) tableauAbonne.getModel();
                    model.removeRow(selectedRow); 
                    JOptionPane.showMessageDialog(null, "Abonné supprimé avec succès !");
                    clearAbonne();
                    miseAjourTableauAbonne();
                    chargerAbonneId();
                } else {
                    JOptionPane.showMessageDialog(null, "Erreur lors de la suppression de l'abonné.", "Erreur", JOptionPane.ERROR_MESSAGE);
                }
            }
        }

    }//GEN-LAST:event_btnSupprimerAbonneActionPerformed

    private void btnAnnulerAbonneActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAnnulerAbonneActionPerformed
        // TODO add your handling code here:
        clearAbonne();
    }//GEN-LAST:event_btnAnnulerAbonneActionPerformed

    private void btnAnnulerAbonnementActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAnnulerAbonnementActionPerformed
        // TODO add your handling code here:
        clearAbonnement();
    }//GEN-LAST:event_btnAnnulerAbonnementActionPerformed

    private void btnModifierAbonneActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModifierAbonneActionPerformed
        // TODO add your handling code here:
        if (isEmptyAbonne()) {
            try {
                int idAbonne;
                try {
                    idAbonne = Integer.parseInt(txtIdAbonne.getText());
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null, "Veuillez sélectionner un abonné valide à modifier.", "Erreur", JOptionPane.ERROR_MESSAGE);
                    return; 
                }
                int selectedRow = tableauAbonne.getSelectedRow();
                if (selectedRow == -1) {
                    JOptionPane.showMessageDialog(null, "Veuillez sélectionner un abonné dans le tableau.", "Erreur", JOptionPane.ERROR_MESSAGE);
                    return; 
                }
                String nomAbonne = txtNomAbonne.getText();
                String prenomAbonne = txtPrenomAbonne.getText();
                String numTelephoneAbonne = txtNumeroTelephoneAbonne.getText();
                Abonne abonne = new Abonne(idAbonne, nomAbonne, prenomAbonne, numTelephoneAbonne);
                boolean resultat = AbonneOperationBD.modifierAbonne(abonne);
                if (resultat) {
                    model = (DefaultTableModel) tableauAbonne.getModel();
                    model.setValueAt(idAbonne, selectedRow, 0);  
                    model.setValueAt(nomAbonne, selectedRow, 1); 
                    model.setValueAt(prenomAbonne, selectedRow, 2);
                    model.setValueAt(numTelephoneAbonne, selectedRow, 4);
                    JOptionPane.showMessageDialog(null, "Modification effectuée avec succès");
                    clearAbonne();
                    miseAjourTableauAbonne();
                } else {
                    JOptionPane.showMessageDialog(null, "Erreur lors de la modification de l'abonné.", "Erreur", JOptionPane.ERROR_MESSAGE);
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Une erreur est survenue : " + ex.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        }

    }//GEN-LAST:event_btnModifierAbonneActionPerformed

    private void btnRechercheAbonneActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRechercheAbonneActionPerformed
        // TODO add your handling code here:
    String nomRecherche = txtRechercheAbonne.getText().trim();
    if (nomRecherche.isEmpty()) {
        JOptionPane.showMessageDialog(null, "Veuillez entrer le nom de l'abonné.", "Erreur", JOptionPane.ERROR_MESSAGE);
        return;
    }
    try {
        String query = "SELECT * FROM abonne WHERE nom LIKE ?";
        pst = conn.prepareStatement(query);
        pst.setString(1, "%" + nomRecherche + "%"); 

        rs = pst.executeQuery();
        DefaultTableModel newModel = new DefaultTableModel(new Object[]{
            "ID", "Nom", "Prenom", "Date d'inscription", "Numero de telephone", "Statut de souscription"
        }, 0);
        boolean found = false;
        while (rs.next()) {
            newModel.addRow(new Object[]{
                rs.getInt("id"),
                rs.getString("nom"),
                rs.getString("prenom"),
                rs.getDate("date_inscription"),
                rs.getString("numero_telephone"),
                rs.getString("statut_souscription")
            });
            found = true;
        }
        tableauAbonne.setModel(newModel);
        if (!found) {
            JOptionPane.showMessageDialog(null, "Aucun abonné trouvé avec ce nom.", "Information", JOptionPane.INFORMATION_MESSAGE);
        }

    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(null, "Erreur lors de la recherche : " + ex.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        Logger.getLogger(Dashboard.class.getName()).log(Level.SEVERE, "Erreur lors de la recherche d'un abonné", ex);
    }

    }//GEN-LAST:event_btnRechercheAbonneActionPerformed

    private void btnActualiserAbonneActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualiserAbonneActionPerformed
        // TODO add your handling code here:
        try {
            model = (DefaultTableModel) tableauAbonne.getModel();
            model.setRowCount(0);
            miseAjourTableauAbonne(); 

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur lors de l'actualisation : " + e.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        }

    }//GEN-LAST:event_btnActualiserAbonneActionPerformed

    private void btnModifierAbonnementActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModifierAbonnementActionPerformed
        // TODO add your handling code here:
        if(isEmptyAbonnement()){
            try {
                int idAbonnement;
                try {
                    idAbonnement = Integer.parseInt(txtIdAbonnement.getText());

                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null, "Veuillez sélectionner un abonnement valide à modifier.", "Erreur", JOptionPane.ERROR_MESSAGE);
                    return; 
                }
                int selectedRow = tableauAbonnement.getSelectedRow();
                if (selectedRow == -1) {
                    JOptionPane.showMessageDialog(null, "Veuillez sélectionner un abonnement dans le tableau.", "Erreur", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                String libelleAbonnement = txtLibelleAbonnement.getText();
                int dureeAbonnement = Integer.parseInt(txtDureeAbonnement.getText());
                String prixMensuelAbonnement = txtPrixMensuelAbonnement.getText();

                Abonnement abonnement = new Abonnement(idAbonnement, libelleAbonnement, dureeAbonnement, prixMensuelAbonnement);
                boolean resultat = AbonnementOperationBD.modifierAbonnement(abonnement);
                if (resultat) {
                    model = (DefaultTableModel) tableauAbonnement.getModel();
                    model.setValueAt(idAbonnement, selectedRow, 0);  
                    model.setValueAt(libelleAbonnement, selectedRow, 1);  
                    model.setValueAt(dureeAbonnement, selectedRow, 2);  
                    model.setValueAt(prixMensuelAbonnement, selectedRow, 3); 
                    JOptionPane.showMessageDialog(null, "Modification effectuée avec succès");
                    clearAbonnement();
                    miseAjourTableauAbonnement();
                } else {
                    JOptionPane.showMessageDialog(null, "Erreur lors de la modification de l'abonnement.", "Erreur", JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Une erreur est survenue : " + ex.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_btnModifierAbonnementActionPerformed

    private void tableauAbonnementMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableauAbonnementMouseClicked
        // TODO add your handling code here:
        model = (DefaultTableModel) tableauAbonnement.getModel();
        indexLigne = tableauAbonnement.getSelectedRow();
        txtIdAbonnement.setText(model.getValueAt(indexLigne, 0).toString());  
        txtLibelleAbonnement.setText(model.getValueAt(indexLigne, 1).toString());
        txtDureeAbonnement.setText(model.getValueAt(indexLigne, 2).toString());
        txtPrixMensuelAbonnement.setText(model.getValueAt(indexLigne, 3).toString());

    }//GEN-LAST:event_tableauAbonnementMouseClicked

    private void btnSupprimerAbonnementActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSupprimerAbonnementActionPerformed
        // TODO add your handling code here:
        if(isEmptyAbonnement()){
            int selectedRow = tableauAbonnement.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(null, "Veuillez sélectionner un abonné à supprimer.", "Erreur", JOptionPane.ERROR_MESSAGE);
                return; 
            }
            int idAbonnement = (int) tableauAbonnement.getValueAt(selectedRow, 0);
            int yesOrNo = JOptionPane.showConfirmDialog(null, "Vous êtes sûr de vouloir supprimer ?", "Abonnement supprimé", JOptionPane.OK_CANCEL_OPTION, 0);
            if (yesOrNo == JOptionPane.OK_OPTION) {

                boolean resultat = AbonnementOperationBD.supprimerAbonnement(idAbonnement);
                if (resultat) {
                    model = (DefaultTableModel) tableauAbonnement.getModel();
                    model.removeRow(selectedRow); 
                    JOptionPane.showMessageDialog(null, "Abonnement supprimé avec succès !");
                    clearAbonnement();
                    miseAjourTableauAbonnement();
                    chargerAbonnementId();

                } else {
                    JOptionPane.showMessageDialog(null, "Erreur lors de la suppression de l'abonnement.", "Erreur", JOptionPane.ERROR_MESSAGE);
                }
            }
        }
        
    }//GEN-LAST:event_btnSupprimerAbonnementActionPerformed

    private void btnRechercherAbonnementActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRechercherAbonnementActionPerformed
        // TODO add your handling code here:
       String libelleRecherche = txtRechercheAbonnement.getText().trim();
    if (libelleRecherche.isEmpty()) {
        JOptionPane.showMessageDialog(null, "Veuillez entrer le libellé de l'abonnement.", "Erreur", JOptionPane.ERROR_MESSAGE);
        return;
    }

    try {
        String query = "SELECT * FROM abonnement WHERE libelle LIKE ?";
        pst = conn.prepareStatement(query);
        pst.setString(1, "%" + libelleRecherche + "%"); 

        rs = pst.executeQuery();
        DefaultTableModel newModel = new DefaultTableModel(new Object[]{
            "ID", "Libellé de l'offre", "Durée (mois)", "Prix Mensuel"
        }, 0);

        boolean found = false;
        while (rs.next()) {
            newModel.addRow(new Object[]{
                rs.getInt("id"),
                rs.getString("libelle"),
                rs.getInt("duree_mois"),
                rs.getDouble("prix_mensuel")
            });
            found = true;
        }
        tableauAbonnement.setModel(newModel);
        if (!found) {
            JOptionPane.showMessageDialog(null, "Aucun abonnement trouvé avec ce libellé.", "Information", JOptionPane.INFORMATION_MESSAGE);
        }

    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(null, "Erreur lors de la recherche : " + ex.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        Logger.getLogger(Dashboard.class.getName()).log(Level.SEVERE, "Erreur lors de la recherche d'un abonnement", ex);
    }
       
    }//GEN-LAST:event_btnRechercherAbonnementActionPerformed

    private void btnActualiserAbonnementActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualiserAbonnementActionPerformed
        // TODO add your handling code here:
        try {
            model = (DefaultTableModel) tableauAbonnement.getModel();
            model.setRowCount(0);
            miseAjourTableauAbonnement(); 

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur lors de l'actualisation : " + e.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnActualiserAbonnementActionPerformed

    private void selectionIdAbonneActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_selectionIdAbonneActionPerformed
        // TODO add your handling code here:
        afficherNomAbonne();
    }//GEN-LAST:event_selectionIdAbonneActionPerformed

    private void selectionIdAbonnementActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_selectionIdAbonnementActionPerformed
        // TODO add your handling code here:
        afficherNomAbonnement();
    }//GEN-LAST:event_selectionIdAbonnementActionPerformed

    private void btnSouscrireAbonneActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSouscrireAbonneActionPerformed
        // TODO add your handling code here:
        int abonneId=Integer.parseInt((String) selectionIdAbonne.getSelectedItem());
        int abonnementId=Integer.parseInt((String) selectionIdAbonnement.getSelectedItem());
        
        Souscription souscription=new Souscription(abonneId,abonnementId);
        boolean resultat=SouscriptionOperationBD.souscrireAbonne(souscription); 
        if(resultat){
             try {
            PreparedStatement pst = conn.prepareStatement("UPDATE abonne SET statut_souscription = ? WHERE id = ?");
            pst.setString(1, "Actif");
            pst.setInt(2, abonneId);
            pst.executeUpdate();
            pst.close();
        } catch (SQLException ex) {
            Logger.getLogger(Dashboard.class.getName()).log(Level.SEVERE, "Erreur lors de la mise à jour du statut de l'abonné", ex);
        }

        JOptionPane.showMessageDialog(null, "Souscription ajoutée avec succès !");
        miseAjourTableauSouscription();
        miseAjourTableauAbonne();
        }else{
            JOptionPane.showMessageDialog(null, "Erreur lors de l'ajout de la souscription.");
        }
        
    }//GEN-LAST:event_btnSouscrireAbonneActionPerformed

    private void btnSupprimerSouscriptionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSupprimerSouscriptionActionPerformed
        // TODO add your handling code here:
        int selectedRow = tableauSouscription.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(null, "Veuillez sélectionner une souscription à supprimer.", "Erreur", JOptionPane.ERROR_MESSAGE);
                return; 
            }
            int idSouscription = (int) tableauSouscription.getValueAt(selectedRow, 0);
            int yesOrNo = JOptionPane.showConfirmDialog(null, "Vous êtes sûr de vouloir supprimer ?", "souscription supprimé", JOptionPane.OK_CANCEL_OPTION, 0);
            if (yesOrNo == JOptionPane.OK_OPTION) {

                boolean resultat = SouscriptionOperationBD.supprimerSouscription(idSouscription);
                if (resultat) {
                    model = (DefaultTableModel) tableauSouscription.getModel();
                    model.removeRow(selectedRow); 
                    JOptionPane.showMessageDialog(null, "souscription supprimé avec succès !");
                    miseAjourTableauSouscription();

                } else {
                    JOptionPane.showMessageDialog(null, "Erreur lors de la suppression de la souscription.", "Erreur", JOptionPane.ERROR_MESSAGE);
                }
            }
    }//GEN-LAST:event_btnSupprimerSouscriptionActionPerformed

    private void btnRechercherSouscriptionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRechercherSouscriptionActionPerformed
        // TODO add your handling code here:
        if (txtRechercheSouscription.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Veuillez entrer l'ID de la souscription.", "Erreur", JOptionPane.ERROR_MESSAGE);
            return;
        }
        try {
            int idRecherche = Integer.parseInt(txtRechercheSouscription.getText());
            model = (DefaultTableModel) tableauSouscription.getModel();
            int rowCount = model.getRowCount(); 
            boolean found = false;
            DefaultTableModel newModel = new DefaultTableModel(new Object[]{
                "ID", "Libellé de l'offre", "Durée(mois)", "Prix Mensuel"}, 0); 
            for (int i = 0; i < rowCount; i++) {
                int idSouscription = (int) model.getValueAt(i, 0);
                if (idSouscription == idRecherche) {
                    newModel.addRow(new Object[]{
                        model.getValueAt(i, 0), 
                        model.getValueAt(i, 1), 
                        model.getValueAt(i, 2), 
                        model.getValueAt(i, 3), 
                    });

                    found = true;
                    break; 
                }
            }
            tableauSouscription.setModel(newModel);
            if (!found) {
                JOptionPane.showMessageDialog(null, "Aucune souscription trouvé avec cet ID.", "Information", JOptionPane.INFORMATION_MESSAGE);
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Veuillez entrer un ID valide (nombre).", "Erreur", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur lors de la recherche : " + e.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        }
       
    }//GEN-LAST:event_btnRechercherSouscriptionActionPerformed

    private void btnActualiserSouscriptionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualiserSouscriptionActionPerformed
        // TODO add your handling code here:
        try {
            model = (DefaultTableModel) tableauSouscription.getModel();
            model.setRowCount(0);
               miseAjourTableauSouscription();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur lors de l'actualisation : " + e.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnActualiserSouscriptionActionPerformed

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed
        // TODO add your handling code here:
        int yesOrNo = JOptionPane.showConfirmDialog(null, "Vous êtes sûr de vouloir vous déconnecter ?", "deconnexion", JOptionPane.OK_CANCEL_OPTION, 0);
            if (yesOrNo == JOptionPane.OK_OPTION) {
                new LoginForm().setVisible(true);
                this.setVisible(false);
            } else {
                JOptionPane.showMessageDialog(null, "Erreur lors de la deconnexion.", "Erreur", JOptionPane.ERROR_MESSAGE);
            }
       
    }//GEN-LAST:event_btnLogoutActionPerformed

    private void txtAbonneActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtAbonneActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtAbonneActionPerformed

    private void tableauSouscriptionMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableauSouscriptionMouseClicked
        // TODO add your handling code here:
        model = (DefaultTableModel) tableauSouscription.getModel();
        indexLigne = tableauSouscription.getSelectedRow();
        selectionIdAbonne.setSelectedItem(model.getValueAt(indexLigne, 1).toString());  
        selectionIdAbonnement.setSelectedItem(model.getValueAt(indexLigne, 2).toString());
    }//GEN-LAST:event_tableauSouscriptionMouseClicked

    /**
     * @param args the command line arguments 
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Dashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Dashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Dashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Dashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */  
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Dashboard().setVisible(true);  
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel PanelTableauAbonnement;
    private javax.swing.JLabel abonneActifs;
    private javax.swing.ButtonGroup boutonActifOuInactif;
    private javax.swing.JButton btnActualiserAbonne;
    private javax.swing.JButton btnActualiserAbonnement;
    private javax.swing.JButton btnActualiserSouscription;
    private javax.swing.JButton btnAjouterAbonne;
    private javax.swing.JButton btnAjouterAbonnement;
    private javax.swing.JButton btnAnnulerAbonne;
    private javax.swing.JButton btnAnnulerAbonnement;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnModifierAbonne;
    private javax.swing.JButton btnModifierAbonnement;
    private javax.swing.JButton btnRechercheAbonne;
    private javax.swing.JButton btnRechercherAbonnement;
    private javax.swing.JButton btnRechercherSouscription;
    private javax.swing.JButton btnSouscrireAbonne;
    private javax.swing.JButton btnSupprimerAbonne;
    private javax.swing.JButton btnSupprimerAbonnement;
    private javax.swing.JButton btnSupprimerSouscription;
    private javax.swing.JLabel chiffreAffaires;
    private javax.swing.JTabbedPane corpsPrincipal;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JLabel labelAbonne;
    private javax.swing.JLabel labelDureeAbonnement;
    private javax.swing.JLabel labelIdAbonne;
    private javax.swing.JLabel labelIdAbonnement;
    private javax.swing.JLabel labelLibelle;
    private javax.swing.JLabel labelLibelleAbonnement;
    private javax.swing.JLabel labelNomAbonne;
    private javax.swing.JLabel labelNumTelephoneAbonne;
    private javax.swing.JLabel labelPrenomAbonne;
    private javax.swing.JLabel labelPrixMensuelAbonnement;
    private javax.swing.JLabel labelRechercheAbonne;
    private javax.swing.JLabel labelRechercheAbonnement;
    private javax.swing.JLabel labelRechercheSouscription;
    private javax.swing.JLabel labelTitre;
    private javax.swing.JLabel libIdAbonne;
    private javax.swing.JLabel libIdAbonnement;
    private javax.swing.JPanel panelAbonne;
    private javax.swing.JPanel panelAbonnement;
    private javax.swing.JPanel panelBoutonsAbonne;
    private javax.swing.JPanel panelBoutonsAbonnement;
    private javax.swing.JPanel panelBoutonsSouscription;
    private javax.swing.JPanel panelFormulaireAbonne;
    private javax.swing.JPanel panelFormulaireAbonnement;
    private javax.swing.JPanel panelFormulaireSouscription;
    private javax.swing.JPanel panelIdAbonneAbonnement;
    private javax.swing.JPanel panelOperationAbonne;
    private javax.swing.JPanel panelOperationAbonnement;
    private javax.swing.JPanel panelOperationSouscription;
    private javax.swing.JPanel panelPrincipale;
    private javax.swing.JPanel panelRechercheAbonne;
    private javax.swing.JPanel panelRechercheAbonnement;
    private javax.swing.JPanel panelRechercheSouscription;
    private javax.swing.JPanel panelSouscription;
    private javax.swing.JPanel panelStatistique;
    private javax.swing.JPanel panelTableauAbonne;
    private javax.swing.JPanel panelTableauSouscription;
    private javax.swing.JPanel panelTitre;
    private javax.swing.JComboBox<String> selectionIdAbonne;
    private javax.swing.JComboBox<String> selectionIdAbonnement;
    private javax.swing.JTable tableauAbonne;
    private javax.swing.JTable tableauAbonnement;
    private javax.swing.JTable tableauSouscription;
    private javax.swing.JTextField txtAbonne;
    private javax.swing.JTextField txtDureeAbonnement;
    private javax.swing.JTextField txtIdAbonne;
    private javax.swing.JTextField txtIdAbonnement;
    private javax.swing.JTextField txtLibelle;
    private javax.swing.JTextField txtLibelleAbonnement;
    private javax.swing.JTextField txtNomAbonne;
    private javax.swing.JTextField txtNumeroTelephoneAbonne;
    private javax.swing.JTextField txtPrenomAbonne;
    private javax.swing.JTextField txtPrixMensuelAbonnement;
    private javax.swing.JTextField txtRechercheAbonne;
    private javax.swing.JTextField txtRechercheAbonnement;
    private javax.swing.JTextField txtRechercheSouscription;
    // End of variables declaration//GEN-END:variables
}
