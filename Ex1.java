//Gustavo Pereira da Silva
import java.util.Scanner;
public class Ex1 {
    public static void main (String[] args){
        Scanner leitor = new Scanner(System.in);
        int contador = 100;
        
        while (contador<=200) {
            System.out.println(contador + " ");
            contador++;
        }
        leitor.close();
    }
}
