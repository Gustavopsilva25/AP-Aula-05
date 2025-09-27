//Gustavo Pereira da Silva
import java.util.Scanner;
public class Ex6 {
 public static void main(String[] args) {
 Scanner leitor = new Scanner(System.in);

 int contador = 0;
 int acumulador = 0 ;
 int menor = Integer.MAX_VALUE    ;

 while (contador < 10) {
    System.out.println("Digite o " + (contador + 1) + "º número: ");
    int numero = leitor.nextInt();

    if (numero < menor) {
       menor = numero;
     }
    contador++;
    acumulador++;
    
}
 System.out.println("Menor Número é " + menor);
}
}