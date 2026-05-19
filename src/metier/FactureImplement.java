package metier;

import Entities.DB;
import Entities.Facture;

import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.List;

public class FactureImplement implements IFacture {

    private DB db = new DB();
    private ResultSet result;
    private int okay;

    @Override
    public int Add(Facture facture) {
        String sql = "Insert into facture values (null,?,?,?,?)";
        try {
            SimpleDateFormat formatter = new SimpleDateFormat("YYYY-MM-dd");
            db.initPrepare(sql);
            db.getPs().setString(1,formatter.format(facture.getDateFacture()));
            db.getPs().setInt(2,facture.getConsommation());
            db.getPs().setInt(3,facture.getPrix());
            db.getPs().setBoolean(4,facture.isPaiement());
            db.ExecuteUpdate();
            db.closeConnection();
        } catch (Exception e){
            e.printStackTrace();
        }
        return okay;
    }

    @Override
    public List <Facture> ListeFactures() {
        String sql = "select * from facture";
        try {
            db.closeConnection();
        } catch (Exception e){
            e.printStackTrace();
        }
        return List.of();
    }

    @Override
    public int Update(Facture facture) {
        return 0;
    }
}
