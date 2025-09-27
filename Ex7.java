//Gustavo Pereira da Silva
import java.util.Scanner;
public class Ex7 {
 public static void main(String[] args) {
 Scanner leitor = new Scanner(System.in);
    int contador = 0;
    int obesidade = 0;

    while (contador < 10) {
        System.out.println(" Digite a altura (em metros): ");
        double altura = leitor.nextDouble();

        System.out.println("Digite peso (em kg): ");
        double peso = leitor.nextDouble();
        
        double imc = peso / (altura * altura);

        System.out.printf("IMC: %.2f%n" , imc);

        if (imc >= 18.5 && imc <= 24.9) {
            System.out.println("Parabéns, Você está sem obesidade");
            obesidade++;
        }else{
            System.out.println(" Que pena você está obeso");
        }
    contador++;
    
        
    }  
    System.out.println("\n Quantidade de pessoas sem obesidade: (IMC entre 18.5 e 24.9)" + obesidade); 






 }
}