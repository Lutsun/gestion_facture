package metier;

import Entities.DB;
import Entities.Facture;

import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

public class FactureImplement implements IFacture {

    private DB db = new DB();
    private ResultSet result;
    private int okay;

    @Override
    public int Add(Facture facture) {
        String sql = "Insert into facture values (null,?,?,?,?)";
        try {
            SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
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
        List <Facture> factures = new ArrayList<Facture>();
        String sql = "select * from facture";
        try {
            db.initPrepare(sql);
            result = db.ExecuteSelect();
            while (result.next()){
                Facture facture = new Facture();
                facture.setIdFacture(result.getInt("idFacture"));
                SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
                facture.setDateFacture(formatter.parse(result.getString("dateFacture")));
                facture.setConsommation(result.getInt("consommation"));
                facture.setPrix(result.getInt("prix"));
                facture.setPaiement(result.getBoolean("paiement"));
                factures.add(facture);
            }
            db.closeConnection();
        } catch (Exception e){
            e.printStackTrace();
        }
        return factures;
    }

    @Override
    public int Update(Facture facture) {
        return 0;
    }
}
