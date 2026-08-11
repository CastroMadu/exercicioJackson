import java.util.Scanner;

public class Calculo {
    public static void main(String args[]){
             Scanner entrada = new Scanner(System.in);
             System.out.println("=== Calculos ===");


        try{

            int opcao = 0;

            while (opcao != 4){

            System.out.println("1 - área de um quadrado");
            System.out.println("2 - área de um circulo");
            System.out.println("3 - perímetro de um retangulo");
            System.out.println("4 - sair");

            System.out.println("Selecione uma opção");
            opcao = entrada.nextInt(); //tipo da variavel 
            
            switch (opcao){
                case 1:
                    System.out.println("Digite o lado do quadrado: ");
                    int ladoQ = (int) entrada.nextDouble(); //tipo da variavel 
                    double areaQ = ladoQ * ladoQ;
                    System.out.println("O resultado é: " + areaQ);
                break;

                case 2:
                    System.out.println("Digite o raio do circulo: ");
                    int raio = (int) entrada.nextDouble(); //tipo da variavel 
                    double areaC = 3.14 * (raio * raio);
                    System.out.println("A area do circulo é: " + areaC);
                break;

                case 3:
                    System.out.println("Digite o valor da base: ");
                    int base = (int) entrada.nextDouble(); //tipo da variavel 
                    System.out.println("Digite a altura: ");
                    int a = (int) entrada.nextDouble(); //tipo da variavel 
                    double perimetro = 2 * (base + a);
                    System.out.println("O perímetro do retângulo é: " + perimetro);
                break;

                case 4:
                System.out.println("Programa encerrado.");
                break;

                default:
                System.out.println("Opção inválida.");
            }
        }
     }   catch (Exception e){
            System.out.println("Digite apenas números!");
            entrada.nextLine(); // para limpar a entrada errada 
        }

         entrada.close();
    } 
    

    
}
