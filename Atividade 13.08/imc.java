import java.util.Scanner;

public class imc {

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Insira sua altura e seu peso abaixo: ");
        double altura = scanner.nextDouble();
        double peso = scanner.nextDouble();

        double IMC = peso/(altura*altura);
        System.out.println("Seu IMC é: " +  IMC);

        scanner.close();
    }
}