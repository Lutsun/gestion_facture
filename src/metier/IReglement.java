package metier;

import Entities.Reglement;

import java.util.List;

public interface IReglement {
    int addReglement(Reglement reglement);
    List<Reglement> Liste_Reglements();
    List<Reglement> Liste_ReglementsByFacture(int idFacture);
    int updateReglement(Reglement reglement);
}
