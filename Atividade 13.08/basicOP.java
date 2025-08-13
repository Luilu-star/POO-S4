import java.util.Scanner;

public class basicOP {

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        System.out.println("Insira 2 números para as operações: ");
        int num1 = scanner.nextInt();
        int num2 = scanner.nextInt();

        System.out.println("Resultados das operações: ");
        System.out.println("Soma: " + (num1+num2) + "| Subtração: " + (num1-num2) + "| Multiplicação: " + (num1*num2) + "| Divisão: " + (num1/num2));

        scanner.close();
    }
}