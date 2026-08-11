import java.util.Scanner;

public class Temperatura {
     public static void main(String args[]){

        Scanner entrada = new Scanner(System.in);
        System.out.println("=== Conversor de temperatura ===");
        int opcao = 0;

        while (opcao != 4){

        try{

            System.out.println("1 - Celsius para Fahrenheit");
            System.out.println("2 - Fahrenheit para Celsius");
            System.out.println("3 - sair");

            System.out.println("Selecione uma opção: ");
            opcao = (int) entrada.nextInt();

            switch(opcao){
                case 1:
                System.out.println("Digite o valor em Celsius: ");
                int c = (int) entrada.nextInt();
                double fahrenheit = (c * 9 / 5) + 32;
                System.out.println("O valor, em fahrenheit, é: " + fahrenheit);

                break;

                case 2:
                System.out.println("Digite o valor em fahrenheit: ");
                int f = (int) entrada.nextInt();
                double celsius = (f - 32) * 5 / 9;
                System.out.println("O valor, em celsius, é: " + celsius);
                break;

                case 3:
                System.out.println("Programa encerrado.");
                break;

                default:
                System.out.println("Opção inválida.");
            }
        }catch (Exception e){
            System.out.println("Digite apenas números!");
            entrada.nextLine(); // para limpar a entrada errada        
        }
      }
      entrada.close();
    }
}
