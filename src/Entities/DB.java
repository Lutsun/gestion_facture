package Entities;

import java.sql.*;

public class DB {
    // Parametre pour la connection
    private Connection conn;

    // Pour les requetes de type select
    private ResultSet rs ;
    private PreparedStatement ps ;
    private int okay;

    private void getConnection() {
        String url = "jdbc:mysql://localhost:3306/gestion_facture";
        String user = "root";
        String password = "";

        // Gestion des erreurs
        try {
            // Ouvrir la classe qui gere les methodes
            Class.forName("com.mysql.jdbc.Driver");
            conn = DriverManager.getConnection(url, user, password);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void initPrepare (String sql){
        try {
            getConnection();
            ps = conn.prepareStatement(sql);
        } catch (Exception e){
            e.printStackTrace();
        }
    }
    public ResultSet ExecuteSelect (){
        try {
            rs = ps.executeQuery();
        } catch (Exception e){
            e.printStackTrace();
        }
        return rs;
    }
    public int ExecuteUpdate (){
        try {
            okay = ps.executeUpdate();
        } catch (Exception e){
            e.printStackTrace();
        }
        return okay;
    }
    public void closeConnection() {
        try { if (rs != null) rs.close(); } catch (Exception e) {}
        try { if (ps != null) ps.close(); } catch (Exception e) {}
        try { if (conn != null) conn.close(); } catch (Exception e) {}
    }

    public ResultSet getRs() {
        return rs;
    }

    public PreparedStatement getPs() {
        return ps;
    }

    public void setRs(PreparedStatement ps) {
        this.ps = ps;
    }
}
