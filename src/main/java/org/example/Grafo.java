package org.example;

import java.util.ArrayList;
import java.util.List;

public class Grafo<T> {

    // Lista interna onde mantenho todos os vértices que fazem parte do grafo
    private List<Vertice<T>> vertices;

    public Grafo() {
        // Sempre começo com uma lista vazia pronta para receber vértices novos
        this.vertices = new ArrayList<>();
    }

    // Adiciona um novo vértice ao grafo, caso ainda não exista um igual
    public void adicionaVertice(T dado) {
        if (getVertice(dado) == null) {
            vertices.add(new Vertice<>(dado));
        }
    }

    // Busca um vértice a partir do conteúdo que ele armazena
    public Vertice<T> getVertice(T dado) {
        for (Vertice<T> v : vertices) {
            if (v.getDado().equals(dado)) {
                return v;
            }
        }
        return null;
    }

    // Cria uma conexão (aresta) entre dois vértices, com o peso informado
    public void adicionaAresta(int peso, T origem, T destino) {
        Vertice<T> vOrigem = getVertice(origem);
        Vertice<T> vDestino = getVertice(destino);

        // Só adiciono a aresta se ambos os vértices existirem no grafo
        if (vOrigem != null && vDestino != null) {
            vOrigem.adicionarAresta(peso, vDestino);
        }
    }

    // Retorna todos os vértices armazenados
    public List<Vertice<T>> getVertices() {
        return vertices;
    }

    // Limpa informações temporárias usadas durante execuções de algoritmos
    public void limparVisitas() {
        for (Vertice<T> v : vertices) {
            v.limparVisita();
        }
    }
}
