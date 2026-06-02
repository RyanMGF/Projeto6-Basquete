package application;

import entities.JogadorDeBasquete;

import java.sql.SQLOutput;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        JogadorDeBasquete jogador = new JogadorDeBasquete();
        jogador.nome = "Ryan";
        jogador.idade = 22;
        jogador.altura = 1.88;
        jogador.peso = 115.50;
        jogador.pontos = 0;
        jogador.rebote = 0;
        jogador.assistencia = 0;
        boolean continuar = true;
        int opcao;
        while (continuar) {
            System.out.println("O que deseja fazer? 1 - Bandeja | 2- Arremessar | 3 - Rebote | 4 - Assistencia | 5 - Encerrar");
            switch (opcao = sc.nextInt()) {
                case 1:
                    System.out.println("Ele vai pra bandeja e faz dois pontos!");
                    jogador.bandeja();
                    System.out.println(jogador.pontos);
                    break;
                case 2:
                    System.out.println("Ele arremessa e faz uma bola de 3 pontos!");
                    jogador.arrmemessar();
                    System.out.println(jogador.pontos);
                    break;
                case 3:
                    System.out.println("Ele pega o rebote!");
                    jogador.rebote();
                    System.out.println(jogador.rebote);
                    break;
                case 4:
                    System.out.println("Ele dá uma assistência fenomenal!");
                    jogador.assistencia();
                    System.out.println(jogador.assistencia);
                    break;
                case 5:
                    System.out.println("Jogo encerrado!");
                    continuar = false;
                    break;
            }
        }
        jogador.desempenhoNaPartida();
        System.out.println(jogador);
    }
}