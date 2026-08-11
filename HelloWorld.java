import java.util.Scanner;

public class HelloWorld {
    public static void main(String args[]){

        Scanner entrada = new Scanner(System.in);
        System.out.println("Digite um valor:");
        int a = (int) entrada.nextDouble();
        try{
            if (a >=7){
                System.out.println("Aprovado, sua nota é: " + a);
            }else {
                System.out.println("Reprovado, sua nota é:" + a);
            }
            entrada.close();
        }catch (Exception e){
            System.out.println("erro");
        }
        // for ( int i = 1; i <= 10; i++){
        //     System.out.println(i);
        // }  

        // int a = 7;
        // String msg = a >= 7 ? "Aprovado" : "Reprovado";
        // System.out.println(msg);
    }
}

