import java.util.Scanner; 
import java.util.Random;

public class Sorte {
    public static void main(String[] args) {
    
        Scanner entrada = new Scanner(System.in); 
        Random aleatorio = new Random();

        int numeroSecreto = aleatorio.nextInt(100) + 1; 
        int palpite = 0;

        System.out.println("=== Jogo da sorte ==="); 
        System.out.println("Tente adivinhar o número entre 1 e 100!");

        try{
            while (palpite != numeroSecreto) {

                System.out.print("Digite seu palpite: "); 
                palpite = entrada.nextInt();

                if (palpite < numeroSecreto) { 
                    System.out.println("O número secreto é MAIOR!");
                }

                else if (palpite > numeroSecreto) { 
                    System.out.println("O número secreto é MENOR!"); 
                }
                else { 
                    System.out.println("Parabéns! Você acertou!"); 
                }
           }
        } catch (Exception e){
           System.out.println("Entrada inválida! Digite apenas números inteiros.");
       }
    entrada.close();
  }
}
