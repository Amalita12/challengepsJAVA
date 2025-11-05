import java.util.Scanner;

public class challenge2 {
    public static void main(String[] atgs) {
        Scanner s = new Scanner(System.in);
        System.out.println("Entrez les commandes: UP / Right / Down / Left: ");
        int x =0;
        int y=0;
        while(true){
            String commande = s.next();
            if(commande.equals("stop")){
                break;
            }
            if (commande.equals("up")){
                y+=1;
            }
            else if (commande.equals("down")){
                y-=1;
            }
            else if (commande.equals("right")){
                x+=1;
            }
            else if (commande.equals("left")){
                x-=1;
            }
        }
        System.out.println("("+x+","+y+")");
    }

}
