//Gustavo Pereira da Silva
import java.util.Scanner;
public class Ex8 {
 public static void main(String[] args) {
 Scanner leitor = new Scanner(System.in);
 int alunos = 1;

 while (alunos <= 5){
    System.out.println("\nAluno " + alunos + ":");
    
    double n1,n2;

    do{
        System.out.println("Digite a primeira: (0 a 10)");
        n1 = leitor.nextDouble(); 
        if (n1 < 0 || n1 > 10){
            System.out.println("Nota Invalida. Tente novamente");
        }  
    }while(n1 < 0 || n1 > 10);
    do{
    System.out.print("Digite a segunda nota (0 a 10): ");
    n2 = leitor.nextDouble();
    if (n2 < 0 || n2 > 10) {
    System.out.println("Nota inválida. Tente novamente.");
    }
    }while (n2 < 0 || n2 > 10);

    double media = (n1+n2) / 2.0;
    System.out.printf("Média do aluno foi %d: %.2f\n" , alunos , media);
    alunos++;
}
 
}
}
