import java.util.Scanner;

public class ParImpar {
    @SuppressWarnings("ConvertToTryWithResources")
    public static void main(String[] args) {
        
        Scanner scn = new Scanner(System.in);

        int digito;

        System.out.print("=== PROGRAMA: PAR OU IMPAR? ===");

        System.out.print("\nDigite um número: ");
        if (scn.hasNextInt()) {
        digito = scn.nextInt();

        if (digito % 2 == 0 ) {
            System.out.print("O " + digito + " é PAR");
        }
        else {
            System.out.print("O " + digito + " é IMPAR");
        }
        } else {
            System.out.println(">> ERRO! Somente numeros inteiros são permitidos.");
        }

   
        scn.close();
    }
 }