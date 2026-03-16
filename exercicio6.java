import  java.util.Scanner;
public class exercicio6 {
  public static void main(String []agrs){
        //Declarando as variáveis
        float max   ;
        float caixa1 ;
        float caixa2 ;
        Scanner entrada = new Scanner(System.in);
        System.out.println("Programa para um elevador de carga");
        System.out.println("Digite o peso máximo suportado pelo elevador : ");
        max = entrada.nextFloat();
        System.out.println("Digite o peso da primeira caixa : ");
        caixa1 = entrada.nextFloat();
        System.out.println("Digite o peso da segunda caixa : ");
        caixa2 = entrada.nextFloat();
       if (max>=caixa1+caixa2) {
        System.out.println("O elevador conseguirá transportar");
        
        } else { System.out.println("O elevador não consegue pois a carga ultrapassou o limite de "+max);

        }        
    }    
       
    }
  