import  java.util.Scanner;
public class exercicio7 {
  public static void main(String []agrs){
        //Declarando as variáveis
        int num ;
        Scanner entrada = new Scanner(System.in);
        System.out.println("Programa para efetuar operação ao cubo ou ao quadrado");
        System.out.println("Digite um numero : ");  
        num = entrada.nextInt();
       if (num%2 == 0) {
         
        System.out.println("Ele é par e seu quadrado é: "+num*num);
        
        } else { System.out.println("Ele é ímpar e seu cubo é : "+num*num*num);

        }
        
    }    
       
    }
  
    