package metier;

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
        String sql = "SELECT * FROM facture";
        try {
            db.initPrepare(sql);
            result = db.ExecuteSelect();
            while (result.next()){
                Facture facture = new Facture();
                facture.setIdFacture(result.getInt(1));
                SimpleDateFormat dateFormat = new SimpleDateFormat("YYYY-MM-dd");
                facture.setDateFacture(dateFormat.parse(result.getString(2)));
                facture.setConsommation(result.getInt(3));
                facture.setPrix(result.getInt(4));
                facture.setPaiement(result.getBoolean(5));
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
