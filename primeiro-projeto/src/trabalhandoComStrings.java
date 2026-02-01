public class trabalhandoComStrings {
    public static void main(String[] args) {

        int indice = 0;
        String[] jogadoresDoPalmeiras = {"weverton", "gustavoGomes", "luan", "marcosRocha", "piquerez", "danilo", "ze rafael", "scarpa", "dudu", "rony", "raphaelVeiga"};
        String[] posicao = {"GK", "ZAG", "ZAG/VOL", "LD", "LE", "VOL", "MC/VOL", "PTD/MEI", "PTE/PTD", "ATA/PTE", "MEI/MC"};
    String jogador = jogadoresDoPalmeiras[indice];
    int quantidadeC = jogador.length();




        System.out.println(" o sistema abaixo mostrará informações sobre o jogador selecionado (elenco palmeiras 2021).");
        System.out.println(jogadoresDoPalmeiras[indice] + ", o jogador possui " + quantidadeC + " caracteres em seu nome.");
        System.out.println("posição do atleta:" + posicao[indice] );





    }
}
