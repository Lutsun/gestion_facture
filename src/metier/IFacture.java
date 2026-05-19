package metier;

import Entities.Facture;

import java.util.List;

public interface IFacture {
    public int Add (Facture facture);
    public List<Facture> ListeFactures();
    public int Update (Facture facture);

}
