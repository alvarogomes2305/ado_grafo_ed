package org.example;

import java.util.Scanner;
import java.util.List;

public class AppGrafo {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        // Construção e preparação do grafo
        Grafo<String> grafo = new Grafo<>();
        carregarMapa(grafo);

        System.out.println("=== Trajeto de Caminhos • Parque Taquaral ===");

        // Entrada do usuário
        System.out.print("Ponto inicial: ");
        String origem = entrada.nextLine().trim().toUpperCase();

        System.out.print("Ponto final: ");
        String destino = entrada.nextLine().trim().toUpperCase();

        // Verificação de existência dos vértices
        if (grafo.getVertice(origem) == null || grafo.getVertice(destino) == null) {
            System.out.println("\nErro! Um dos pontos informados não existe no mapa.");
            entrada.close();
            return;
        }

        // Busca pelos trajetos usando Dijkstra
        BuscadorDeCaminhos<String> buscador = new BuscadorDeCaminhos<>();
        List<ResultadoCaminho<String>> opcoes = buscador.encontrarCaminhos(grafo, origem, destino);

        // Exibição do resultado
        if (opcoes.isEmpty()) {
            System.out.println("\nNenhum trajeto disponível entre " + origem + " e " + destino + ".");
        } else {
            System.out.println("\n--- Rotas encontradas ---");
            int indice = 1;

            for (ResultadoCaminho<String> rota : opcoes) {
                System.out.println("\nAlternativa " + indice++);
                System.out.println("Caminho: " + String.join(" -> ", rota.getCaminho()));
                System.out.println("Distância: " + rota.getDistancia() + " metros");
            }
        }

        entrada.close();
    }

    // --------------------------------------------------------------------

    /** Preenche o grafo com os pontos e conexões do parque */
    private static void carregarMapa(Grafo<String> grafo) {

        // Inclusão dos pontos
        for (String ponto : new String[]{
                "A","B","C","D","E","F","G","H","I","J","K",
                "L","M","N","O","P","Q","R","S","T","U","V","X"}) {

            grafo.adicionaVertice(ponto);
        }

        // Conexões bidirecionais com distâncias
        ligar(grafo, 300, "A", "B");
        ligar(grafo, 370, "A", "S");
        ligar(grafo, 317, "A", "X");
        ligar(grafo, 47, "B", "C");
        ligar(grafo, 62, "C", "D");
        ligar(grafo, 141, "C", "H");
        ligar(grafo, 8, "D", "E");
        ligar(grafo, 13, "D", "F");
        ligar(grafo, 230, "G", "I");
        ligar(grafo, 138, "H", "I");
        ligar(grafo, 153, "I", "J");
        ligar(grafo, 512, "J", "K");
        ligar(grafo, 135, "K", "L");
        ligar(grafo, 167, "L", "N");
        ligar(grafo, 50, "L", "M");
        ligar(grafo, 108, "N", "O");
        ligar(grafo, 82, "O", "P");
        ligar(grafo, 215, "P", "Q");
        ligar(grafo, 97, "Q", "R");
        ligar(grafo, 33, "R", "S");
        ligar(grafo, 243, "R", "T");
        ligar(grafo, 38, "S", "V");
        ligar(grafo, 22, "T", "U");
        ligar(grafo, 207, "T", "V");
        ligar(grafo, 210, "U", "V");
        ligar(grafo, 107, "U", "X");
    }

    // --------------------------------------------------------------------

    /** Cria ligação nos dois sentidos **/
    private static void ligar(Grafo<String> g, int distancia, String a, String b) {
        g.adicionaAresta(distancia, a, b);
        g.adicionaAresta(distancia, b, a);
    }
}
