import java.util.Scanner;

public class Somatoria {
    public static void main(String args[]){
        Scanner entrada = new Scanner(System.in);
        System.out.println("=== Somátoria de números ===");
        double soma = 0; 
        double a = 0;

        do{
            try{
                System.out.println("Digite um número: (0 - encerra o programa): ");
                a = (int) entrada.nextDouble();
                soma += a;
            }catch (Exception e){
                System.out.println("Você precisa digitar um número.");

            }
        } while(a != 0);
           System.out.println("Soma = " + soma);
             entrada.close();

    }
}
