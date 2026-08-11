import java.util.Scanner;

public class Calculadora {
        public static void main(String args[]){
             Scanner entrada = new Scanner(System.in);
             System.out.println("=== Calculadora ===");

             int inicio;

             do{ // o do while serve para reiniciar o programa

             try{
             System.out.println("1 - soma");
             System.out.println("2 - subtração");
             System.out.println("3 - multiplicação");
             System.out.println("4 - divisão");

             System.out.println("Selecione uma opção");
             int opcao = (int) entrada.nextInt(); //tipo da variavel 

             System.out.println("Digite o primeiro número:");
             int a = (int) entrada.nextDouble();

             System.out.println("Digite o segundo número:");
             int b = (int) entrada.nextDouble();
             
             switch (opcao) {
                case 1:
                    double soma = a + b;
                    System.out.println("O resultado é: " + soma);

                    break;
                case 2:
                    double subtracao = a - b;
                    System.out.println("O resultado é: " + subtracao);

                    break;

                case 3:
                    double multiplicacao = a * b;
                    System.out.println("O resultado é: " + multiplicacao);

                    break;

                case 4:
                    double divisao = a / b;
                    System.out.println("O resultado é: " + divisao);

                    break;
                  
                default: // sempre unico 
                    System.out.println("Opção inválida ");
 
                    break;
             } }

             catch (Exception e) {
                System.out.println("Você só pode digitar números.");
                entrada.nextLine(); // limpa a entrada
             }
            
            System.out.print("\nDeseja fazer outro cálculo? (1 = Sim / 0 = Não): ");
            inicio = entrada.nextInt();

             } while (inicio == 1);

                entrada.close();
                System.out.println("Programa encerrado.");
        }
}
