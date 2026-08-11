import java.util.Scanner;

public class ParImpar{
    public static void main(String args[]){

        Scanner entrada = new Scanner(System.in);
        System.out.println("=== Par ou Impar? ===");
        int num = 0;

        do{
            try{
             System.out.println("Digite um número: ");
             num = entrada.nextInt(); //tipo da variavel 

             if(num % 2 == 0){
             System.out.println("O número é par!");    
             } else {
            System.out.println("O número é impar!");    
             }

            } catch (Exception e){
             System.out.println("Digite apenas números! ");
            }
        } while (num != -1);
        System.out.println("Programa encerrado");
        entrada.close();
    }
}
