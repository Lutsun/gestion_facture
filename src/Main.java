import Entities.Facture;
import metier.FactureImplement;
import metier.IFacture;
import org.w3c.dom.ls.LSOutput;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Main {
    public static void main(String[] args) throws ParseException, IOException {
        // System.out.println("======================================");
        // System.out.println("======================================");
        // System.out.println("=*=*=*=   Gestion Facture =*=*=*=     ");
        // System.out.println("======================================");
        // System.out.println("======================================");

//        SimpleDateFormat formatter = new SimpleDateFormat("YYYY-MM-dd");
//        Facture facture = new Facture();
//        facture.setDateFacture(formatter.parse("2026-05-20"));
//        facture.setConsommation(20);
//        facture.setPrix(2000);
//        facture.setPaiement(true);
//
//        IFacture factureInterface = new FactureImplement();
//
//        int ok = factureInterface.Add(facture);
//        System.out.println(ok);
        IFacture factureInterface = new FactureImplement();
        List<Facture> facture = factureInterface.ListeFactures();
        File EtatFacture = new File("EtatFacture.csv");
        FileWriter writer = new FileWriter(EtatFacture);
        writer.write("ID;Date ;Consommation ;Prix;Paiement");
        for (Facture f:facture){
            SimpleDateFormat formatter = new SimpleDateFormat("YYYY-MM-dd");
            String fac = "\n" + f.getIdFacture() + " ; " + formatter.format(f.getDateFacture()) + " ; " + f.getConsommation() + " ; " + f.getPrix() + " ; " + f.isPaiement();
            writer.write(fac);
        }
        writer.close();
        System.out.println("Fichier cree avec succes !");
    }
}