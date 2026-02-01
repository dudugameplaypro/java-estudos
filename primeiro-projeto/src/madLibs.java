import java.util.Scanner;
public class madLibs {
    public static void main(String[] args) {
        //Mad Lib Game
        Scanner scanner = new Scanner(System.in);

        String subs1;
        String adj1;
        String adj2;
        String subs2;
        String verb1;
        String verb2;

        System.out.println(" escreva o nome de um jogador da seleção brasileira em atividade: ");
        subs1 = scanner.nextLine();
        System.out.println("escreva um adjetivo bom que voce daria a ele ( ex: habilidoso, genial)");
        adj1 = scanner.nextLine();
        System.out.println("escreva o oposto agr meu jovem, o pior xingamento. ( EM LETRA MAIUSCULA)");
        adj2 = scanner.nextLine();
        System.out.println("escreva o nome do pior jogador que voce ja viu jogan bola ( pode ser vc seu horrivelkkkkkjjjj)");
        subs2 = scanner.nextLine();
        System.out.println("um verbo no infinito por gentileza, um verbo de sentimento ruim ( morrer, matar)");
        verb1 = scanner.nextLine();
        System.out.println("um verbo agr no passado em primeira pessoa (eu), finja que aconteceu algo mt foda, ai vc ---- ( ex eu enlouqueci, eu infartei)");
        verb2 = scanner.nextLine();

        System.out.println("aqui esta a sua história!");
        System.out.println(" ");

        System.out.println("Eu estava vendo o jogo da seleção brasileira no estádio do maracanã, ");
        System.out.println("quando eu vi o " + subs1 + " dominar a bola de frente pro gol");
        System.out.println("Tinha certeza que ele faria o gol porque ele é " + adj1 + ", mas, tudo mudou quando ele furou a bola.");
        System.out.println("IRMÃO, COMO ESSE " + adj2 + " FURA A BOLA NUMA SEMIFINAL DE COPA AMERICA AOS 88 MINUTOS 0X0, N DA VEI");
        System.out.println("sinceramente, eu acho que nem o " + subs2 + " furaria essa bola.");
        System.out.println("naquela hora eu só queria " + verb1 + ", soq do nada o maldito do " + subs1 );
        System.out.println("pega o rebote da jogada, dá um chapeu no Romero, zagueiro da Argentina, corta o Dibu e manda de letra pro gol");
        System.out.println("irmao quando isso aconteceu eu só " + verb2 + " e gritei que nem o corredor do clash royale.");


        scanner.close();
    }
}
