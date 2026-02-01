import java.util.Scanner;

public class calculadordeareadetriangulo {
    public static void iniciar() {
        Scanner scanner = new Scanner(System.in);
        double altura = 0;
        double base = 0;
        double area = 0;


        System.out.print("Qual é a altura do retangulo?");
        altura = scanner.nextDouble();

        System.out.print("qual é a base do retangulo?");
        base = scanner.nextDouble();

        area = altura * base;

        System.out.println("a area do seu retangulo é igual a " + area + "cm²" +
        ", obrigado pela atenção");

    scanner.close();
    }
}
