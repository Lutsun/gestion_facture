package metier;

import Entities.DB;
import Entities.Reglement;

import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.List;

public class ReglementImplement implements IReglement {

    private DB db = new DB();
    private int okay;
    private ResultSet result;

    @Override
    public int addReglement(Reglement reglement) {
        String sql = "INSERT INTO reglement VALUES (null,?,?)";
        try {
            SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
            db.initPrepare(sql);
            db.getPs().setString(1, formatter.format(reglement.getDateReglement()));
            db.getPs().setInt(2,reglement.getFactureReglement().getIdFacture());
            okay = db.ExecuteUpdate();
            db.closeConnection();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return okay;
    }

    @Override
    public List<Reglement> Liste_Reglements() {
        String sql = "select * from facture";
        try {
            db.initPrepare(sql);
            db.ExecuteSelect();
            result = db.getRs();
            db.closeConnection();
        } catch (Exception e){
            e.printStackTrace();
        }
        return List.of();
    }

    @Override
    public List<Reglement> Liste_ReglementsByFacture(int idFacture) {
        return List.of();
    }

    @Override
    public int updateReglement(Reglement reglement) {
        String sql = "UPDATE reglement SET dateReglement = ?, idFacture = ? WHERE idreglement = ?";
        try {
            SimpleDateFormat formatter = new SimpleDateFormat("YYYY-MM-dd");
            db.initPrepare(sql);
            db.getPs().setString(1, formatter.format(reglement.getDateReglement()));
            db.getPs().setInt(2, reglement.getFactureReglement().getIdFacture());
            db.getPs().setInt(3, reglement.getIdreglement());
            okay = db.ExecuteUpdate();
            db.closeConnection();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return okay;
    }
}

