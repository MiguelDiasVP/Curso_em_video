
import java.util.Scanner;

public class VotoOpcional {

    @SuppressWarnings("ConvertToTryWithResources")
    public static void main(String[] args) {
    
        Scanner scn = new Scanner(System.in);

        int ano, idade;

        System.out.print("INFORME SEU ANO DE NASCIMENTO: ");
        if (scn.hasNextInt()) {
        
            ano = scn.nextInt();
            idade = 2026 - ano;

        if (idade < 16) {
            System.out.println("Voto não permitido.");
        }
        else if ((idade >= 16 && idade < 18) || (idade > 70)) {
            System.out.println("Voto optativo.");
        }
        else {
            System.out.println("Voto obrigatório.");
        }
            }
            else {
            System.out.println(">> ERRO. Somente numeros são permitidos.");
        }

        scn.close();

    }
}