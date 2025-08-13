import java.util.Scanner;

public class perimetro {
    
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        System.out.println("Insira o comprimento dos lados par o cálculo do perímetro: ");
        double lado1 = scanner.nextDouble();
        double lado2 = scanner.nextDouble();
        double lado3 = scanner.nextDouble();
        double lado4 = scanner.nextDouble();

        System.out.println("O perímetro da seu espaço é: " + (lado1+lado2+lado3+lado4) + "m");
        scanner.close();
    }
}
