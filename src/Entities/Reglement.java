package Entities;

import java.util.Date;

public class Reglement {
    private int Idreglement;
    private Date dateReglement;
    private Facture facture;

    public int getIdreglement() {
        return Idreglement;
    }

    public void setIdreglement(int idreglement) {
        Idreglement = idreglement;
    }

    public Date getDateReglement() {
        return dateReglement;
    }

    public void setDateReglement(Date dateReglement) {
        this.dateReglement = dateReglement;
    }

    public Facture getFacture() {
        return facture;
    }

    public void setFacture(Facture facture) {
        this.facture = facture;
    }

    public Facture getFactureReglement() {
        return getFactureReglement();
    }
}


