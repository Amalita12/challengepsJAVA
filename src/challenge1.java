import java.util.Scanner;

public class challenge1 {
    public static void main (String[]args){
        Scanner s= new Scanner(System.in);
                System.out.println("Entrez votre consommation mensuelle: ");
                        float cons = s.nextFloat();

        if (cons <= 100) {
           cons=(float) (cons*0.8);
        System.out.println("Facture avant taxe : " +cons);
        } else if(cons>101 && cons<300){
        cons=(float) (cons*1.2);
            System.out.println("Facture avant taxe : " +cons);

        } else if(cons>301){
            cons=(float) (cons*1.5);
            System.out.println("Facture avant taxe : " +cons);
        }
        float taxe;

        taxe= (float) (cons*0.1);
        System.out.println("Taxe (10%): "+ taxe);

        float factureTotale;
        factureTotale = cons+taxe;
        System.out.println("Facture totale : "+factureTotale);




    }
}
