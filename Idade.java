import java.util.Scanner;

public class Idade {
    public static void main(String args[]){
        Scanner entrada = new Scanner(System.in);
        System.out.println("=== Você é maior de idade? ===");
        int inicio; 

        do{
        System.out.println("Digite a sua idade:");
        int id = (int) entrada.nextDouble();
        try{
            if(id < 18){
                System.out.println("Você é menor de idade.");
            }
            else if(id < 60){
                System.out.println("Você é maior de idade.");
            }
            else if(id >= 60){
                System.out.println("Você é idoso.");
            }
        } catch (Exception e){
            System.out.println("a idade não é válida.");
        }

        System.out.print("\nDeseja fazer outro cálculo? (1 = Sim / 0 = Não): ");
        inicio = entrada.nextInt();

        } while (inicio == 1);

        System.out.println("Programa encerrado.");
        entrada.close();
    }
}
