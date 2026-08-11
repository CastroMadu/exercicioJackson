import java.util.Scanner;
import java.util.InputMismatchException;
 
public class Media {
    public static void main(String args[]) {
        Scanner valor = new Scanner(System.in);
        System.out.println("=== Média Aritmética ===");
 
        try {        
            System.out.print("Digite o primeiro número: ");
            double valor1 = valor.nextDouble();
           
            System.out.print("Digite o segundo número: ");
            double valor2 = valor.nextDouble();
           
            System.out.print("Digite o terceiro número: ");
            double valor3 = valor.nextDouble();
 
            if (valor1 < 0 || valor2 < 0 || valor3 < 0) {
                System.out.println("Erro: Apenas números positivos são aceitos.");
            } else {
                double mediaA = (valor1 + valor2 + valor3) / 3;
                System.out.printf("A média aritmética é: " + mediaA);
            }
   
        }
        catch (InputMismatchException e) { // Se digitar um núemro que não seja decimal
            System.out.println("Erro: Entrada inválida! Você deve digitar um número decimal válido.");
        }
        catch (NumberFormatException e) {// Pega erro se inserir algo que não seja um número
            System.out.println("Erro: Falha na conversão do formato numérico.");
        }
        catch (Exception e) { // Qualquer erro cometido
            System.out.println("Ocorreu um erro ");
        }    
            valor.close();
    }
}
