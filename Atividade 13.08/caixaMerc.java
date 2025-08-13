import java.util.Scanner;

public class caixaMerc {

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        System.out.println("|---------Menu---------|");
        System.out.println("|     Café: 7 Reais    |");
        System.out.println("|----------------------|");

        System.out.println("Quantas notas de 5 reais você vai usar?");
        int quantiaNot = scanner.nextInt();

        if  (quantiaNot < 2) {
            System.out.println("Dinheiro insuficiente!");
        } else {
            System.out.println("Compra efetuada!");
            System.out.println("Seu troco: " + (quantiaNot*5 - 7) + "R$");
        }


        scanner.close();
    }
}