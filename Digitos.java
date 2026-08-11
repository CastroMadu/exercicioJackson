import java.util.Scanner;
 
public class Digitos {
    public static void main(String args[]) {
        Scanner valor = new Scanner(System.in);
        System.out.println("=== Quantidade de digitos ===");

 
        try {
            System.out.print("Digite um número inteiro positivo: ");
            String entrada = valor.nextLine(); // Ler a linha de texto
            int numero = Integer.parseInt(entrada); //parseInt tranforma STRING em INT
 
            if (numero <= 0) {
                System.out.println("O número deve ser maior que zero (positivo).");
            } else {
 
                String numeroStr = Integer.toString(numero);
                int contador = 0;
 
                for (int i = 0; i < numeroStr.length(); i++) {
                    contador++;
                }
                System.out.println("O número " + numero + " possui " + contador + " dígitos.");
            }
 
        } catch (Exception e) {
           
            System.out.println("Erro: Entrada inválida. Por favor, digite apenas números inteiros.");
        }
        valor.close();
    }
}