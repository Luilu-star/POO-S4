import java.util.Scanner;

public class minutosCalc {

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        System.out.println("Insira uma minutagem e será devolvida a quantidade de segundos equivalente: ");
        int minutos = scanner.nextInt();
        System.out.println("A quantia equivalente em segundos é: " + (minutos*60));

        scanner.close();
    }
}