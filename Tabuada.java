import java.util.Scanner;

public class Tabuada {
    public static void main(String args[]){
             Scanner entrada = new Scanner(System.in);
             System.out.println("=== Tabuada ===");
             int inicio; 

             do{
                 System.out.println("Digite um número:");
                 int a = (int) entrada.nextInt();
                try{
                    for (int i=1; i<=10; i++){
                         System.out.println(" " + a + " x " + i + " = " + (a * i));
                    }

                } catch (Exception e){
                  System.out.println("O número não é valido, digite outro."); 
                }

                System.out.print("\nDeseja ver a tabuada de outro número? (1 = Sim / 0 = Não): ");
                inicio = entrada.nextInt();

             } while(inicio == 1);
                System.out.println("Programa encerrado.");
                entrada.close();
    }
}
