package entities;

public class JogadorDeBasquete {
    public String nome;
    public int idade;
    public double altura;
    public double peso;
    public int pontos;
    public int rebote;
    public int assistencia;

    public void arrmemessar(){
        pontos = pontos + 3;
    }
    public void bandeja(){
        pontos = pontos + 2;
    }
    public void rebote (){
        rebote = rebote + 1;
    }
    public void assistencia(){
        assistencia = assistencia + 1;
    }

    public void desempenhoNaPartida(){
        if (pontos > 30){
            System.out.println("Ele estava imparavel hoje, atuação de video game!");
        } else if (pontos >= 10 && assistencia >= 10 && rebote >= 10) {
            System.out.println("Minha nossa! Ele termina o jogo com um triplo duplo! ");
        } else if (assistencia >= 15 ) {
            System.out.println("Hoje ele foi o maestro da equipe!");
        } else if (pontos < 10) {
            System.out.println("É um jogo para se esquecer.");
        } else if (rebote >= 15) {
            System.out.println("Ele estava patrulhando hoje! Que baita atuação defensiva!");
        }
    }

    public String toString(){
        return String.format("O jogador %s fez %d pontos , %d rebotes, %d assistencias ", nome, pontos, rebote, assistencia);
    }
}
