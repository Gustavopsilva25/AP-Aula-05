//Gustavo Pereira da Silva
import java.util.Scanner;
public class Ex2 {
 public static void main(String[] args) {
    Scanner leitor = new Scanner(System.in);
    int contador = 0;
    int pares = 0;
    int impares = 0;

    while(contador < 10){
    System.out.print("Digite o " + (contador + 1) + "º número: ");
    int numeros = leitor.nextInt();
    
    
    if(numeros % 2 == 0 ){
        System.out.println(numeros + " é par");
        pares++;
    }else{
        System.out.println(numeros + " é impar");
        impares++;
    }
    contador++;
}
 System.out.println("Total de números pares" + pares);
 System.out.println("Total de números impares" + impares);


    leitor.close();
 }
}