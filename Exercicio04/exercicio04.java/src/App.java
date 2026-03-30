import java.util.Scanner;

// Nome: Icaro Alves Ferreira Sales
// Matrícula: 1261931933

public class App {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite N: ");
        int n = entrada.nextInt();

        
        if (n <= 0) {
            System.out.println("Valor inválido. N deve ser maior que zero.");
        } else {
            
            int contador = 1;

            while (contador <= n) { 
                System.out.println(contador);
                contador = contador + 1;
            }
            System.out.println("Contagem concluída.");
        }
        entrada.close();
    }
}