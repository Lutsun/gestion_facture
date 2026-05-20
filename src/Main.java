import Entities.Facture;
import metier.FactureImplement;
import metier.IFacture;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;

public class Main {
    public static void main(String[] args) throws ParseException, IOException {
        /*
        Facture facture = new Facture();
        SimpleDateFormat dateFormat = new SimpleDateFormat("YYYY-MM-DD");
        facture.setDateFacture(dateFormat.parse("2026-05-19"));
        facture.setConsommation(50);
        facture.setPrix(3500);
        facture.setPaiement(false);

        IFacture factureInterface = new FactureImplement();

        int ok = factureInterface.Add(facture);
        System.out.println(ok);
         */

        IFacture factureInterface = new FactureImplement();
        List <Facture> factures = factureInterface.ListeFactures();
        File etatFacture = new File("etatFacture.csv");
        FileWriter writer = new FileWriter(etatFacture);
        writer.write("ID;Date;Consommation;Prix;Paiement");
        for (Facture f:factures){
            SimpleDateFormat dateFormat = new SimpleDateFormat("YYYY-MM-dd");
            String fac = "\n"+f.getIdFacture()+";"+dateFormat.format(f.getDateFacture())+";"+f.getConsommation()+";"+f.getPrix()+";"+f.isPaiement();
            writer.write(fac);
        }
        writer.close();
        System.out.println("Fichier créé.");
    }
}