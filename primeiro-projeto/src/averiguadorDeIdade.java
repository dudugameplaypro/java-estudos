import javax.imageio.stream.ImageInputStream;
import java.util.Scanner;

public class averiguadorDeIdade{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int idade = 0;

        System.out.println("qual é a sua idade meu amigo?");
        idade = scanner.nextInt();

        if (idade >= 18) {
            System.out.println("você é maior de idade amigo.");
            System.out.println("calculadora iniciando...");
            calculadordeareadetriangulo.iniciar();

        } else if (idade < 0) {
            System.out.println("mentiroso.");

        } else {
            System.out.println("foi mal amigo, voce é um litle bebezinho.");
        }
        scanner.close();
    }
}