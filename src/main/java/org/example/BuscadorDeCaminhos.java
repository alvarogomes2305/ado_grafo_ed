package org.example;

import java.util.*;

public class BuscadorDeCaminhos<T> {

    // Estrutura auxiliar usada só para o Dijkstra.
    // Guarda um vértice junto com a distância atual para que a fila consiga ordenar corretamente.
    private static class NoDistancia<T> implements Comparable<NoDistancia<T>> {
        Vertice<T> vertice;
        int distancia;

        NoDistancia(Vertice<T> vertice, int distancia) {
            this.vertice = vertice;
            this.distancia = distancia;
        }

        // Ordenação baseada na menor distância
        @Override
        public int compareTo(NoDistancia<T> outro) {
            return Integer.compare(this.distancia, outro.distancia);
        }
    }

    // Responsável por procurar o caminho principal e tentar gerar uma alternativa
    public List<ResultadoCaminho<T>> encontrarCaminhos(Grafo<T> grafo, T inicio, T fim) {
        List<ResultadoCaminho<T>> resultados = new ArrayList<>();

        // Primeiro pega o caminho “ideal”
        ResultadoCaminho<T> caminhoBase = dijkstra(grafo, inicio, fim);
        if (caminhoBase == null) {
            return resultados;
        }

        resultados.add(caminhoBase);

        // Agora tento encontrar uma opção alternativa, mexendo nas arestas do caminho original
        List<ResultadoCaminho<T>> alternativas = new ArrayList<>();
        List<T> percurso = caminhoBase.getCaminho();

        for (int i = 0; i < percurso.size() - 1; i++) {
            Vertice<T> u = grafo.getVertice(percurso.get(i));
            Vertice<T> v = grafo.getVertice(percurso.get(i + 1));

            // Remoção temporária das arestas nos dois sentidos
            Aresta<T> uv = u.removerArestaPara(v);
            Aresta<T> vu = v.removerArestaPara(u);

            ResultadoCaminho<T> novoCaminho = dijkstra(grafo, inicio, fim);
            if (novoCaminho != null) {
                alternativas.add(novoCaminho);
            }

            // Recoloca as arestas depois do teste
            u.adicionarAresta(uv);
            v.adicionarAresta(vu);
        }

        // Se existir algum caminho alternativo, escolho o mais curto
        if (!alternativas.isEmpty()) {
            alternativas.sort(Comparator.comparingInt(ResultadoCaminho::getDistancia));
            ResultadoCaminho<T> melhor = alternativas.get(0);

            // Evita adicionar duplicado ou o mesmo trajeto
            if (!melhor.getCaminho().equals(caminhoBase.getCaminho())) {
                resultados.add(melhor);
            }
        }

        return resultados;
    }

    // Implementação do Dijkstra para obter o menor caminho entre dois pontos
    private ResultadoCaminho<T> dijkstra(Grafo<T> grafo, T inicio, T fim) {
        grafo.limparVisitas();

        Vertice<T> origem = grafo.getVertice(inicio);
        Vertice<T> destino = grafo.getVertice(fim);

        Map<Vertice<T>, Integer> dist = new HashMap<>();
        PriorityQueue<NoDistancia<T>> fila = new PriorityQueue<>();

        // Começo assumindo que todo mundo é “inacessível”
        for (Vertice<T> v : grafo.getVertices()) {
            dist.put(v, Integer.MAX_VALUE);
        }

        // Origem começa com distância zero
        dist.put(origem, 0);
        origem.setPredecessor(null);
        fila.add(new NoDistancia<>(origem, 0));

        while (!fila.isEmpty()) {
            NoDistancia<T> atual = fila.poll();
            Vertice<T> u = atual.vertice;

            if (u.isVisitado()) {
                continue;
            }

            u.setVisitado(true);

            // Se chegou no destino, acabou
            if (u.equals(destino)) {
                break;
            }

            // Explora todas as ligações a partir do vértice atual
            for (Aresta<T> ar : u.getArestasSaindo()) {
                Vertice<T> vizinho = ar.getDestino();
                if (!vizinho.isVisitado()) {
                    int novaDist = dist.get(u) + ar.getPeso();

                    // Atualiza se achei um caminho mais curto
                    if (novaDist < dist.get(vizinho)) {
                        dist.put(vizinho, novaDist);
                        vizinho.setPredecessor(u);
                        fila.add(new NoDistancia<>(vizinho, novaDist));
                    }
                }
            }
        }

        return reconstruirCaminho(destino, dist);
    }

    // Reconstrói o trajeto final a partir dos predecessores definidos pelo Dijkstra
    private ResultadoCaminho<T> reconstruirCaminho(Vertice<T> fim, Map<Vertice<T>, Integer> dist) {
        List<T> caminho = new ArrayList<>();
        Vertice<T> atual = fim;

        // Se permaneceu como infinito, nunca alcançou
        if (dist.get(fim) == Integer.MAX_VALUE) {
            return null;
        }

        // Volta pelos predecessores até chegar na origem
        while (atual != null) {
            caminho.add(atual.getDado());
            atual = atual.getPredecessor();
        }

        Collections.reverse(caminho);

        return new ResultadoCaminho<>(caminho, dist.get(fim));
    }
}
