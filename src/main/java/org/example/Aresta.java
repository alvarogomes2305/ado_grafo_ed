package org.example;

public class Aresta<T> {

    // Peso associado a esta ligação (distância, custo, etc.)
    private final int peso;

    // Vértice que esta aresta alcança
    private final Vertice<T> destino;

    // A aresta já nasce sabendo o peso e para onde aponta
    public Aresta(int peso, Vertice<T> destino) {
        this.peso = peso;
        this.destino = destino;
    }

    // Retorna o valor do peso
    public int getPeso() {
        return peso;
    }

    // Retorna o vértice que está no final da ligação
    public Vertice<T> getDestino() {
        return destino;
    }

    // Representação simples da aresta, útil para debug
    @Override
    public String toString() {
        return "[" + destino.getDado() + " | peso=" + peso + "]";
    }
}
