import java.util.Scanner;
public class myfirstScanner {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        String caractere;
        System.out.println("entre com o seu nome meu desgraça: ");
        caractere = leitor.nextLine();
        System.out.println("bem vindo, " + caractere + "!");
        System.out.println("Por favor, não corrompa o sistema. ;)");


        leitor.close();
    }
}
