package org.example;

import java.util.ArrayList;
import java.util.List;

public class Vertice<T> {

    // Valor armazenado nesse vértice (pode ser letra, nome, etc.)
    private T dado;

    // Lista das conexões que saem deste ponto
    private List<Aresta<T>> arestasSaindo;

    // Usado durante os algoritmos de busca para marcar se já passei aqui
    private boolean visitado = false;

    // Guarda qual vértice veio antes desse no caminho calculado
    private Vertice<T> predecessor = null;

    // Quando crio um vértice, já deixo tudo preparado
    public Vertice(T dado) {
        this.dado = dado;
        this.arestasSaindo = new ArrayList<>();
    }

    // Cria uma ligação a partir deste vértice até o destino
    public void adicionarAresta(int peso, Vertice<T> destino) {
        adicionarAresta(new Aresta<>(peso, destino));
    }

    // Remove a ligação que aponta para o destino especificado
    public Aresta<T> removerArestaPara(Vertice<T> destino) {
        Aresta<T> alvo = null;

        for (Aresta<T> a : arestasSaindo) {
            if (a.getDestino().equals(destino)) {
                alvo = a;
                break;
            }
        }

        if (alvo != null) {
            arestasSaindo.remove(alvo);
        }

        return alvo;
    }

    // Adiciona uma aresta já criada
    public void adicionarAresta(Aresta<T> aresta) {
        if (aresta != null) {
            arestasSaindo.add(aresta);
        }
    }

    // Preparo o vértice para uma nova execução do algoritmo de caminho
    public void limparVisita() {
        visitado = false;
        predecessor = null;
    }

    // Devolve o valor armazenado aqui
    public T getDado() {
        return dado;
    }

    // Lista das conexões que partem deste vértice
    public List<Aresta<T>> getArestasSaindo() {
        return arestasSaindo;
    }

    // Marca se já passei ou não por aqui
    public boolean isVisitado() {
        return visitado;
    }

    public void setVisitado(boolean visitado) {
        this.visitado = visitado;
    }

    // Vértice que leva até este no caminho montado
    public Vertice<T> getPredecessor() {
        return predecessor;
    }

    public void setPredecessor(Vertice<T> predecessor) {
        this.predecessor = predecessor;
    }

    // Representação simples do vértice ao imprimir
    @Override
    public String toString() {
        return "Vertice{" + "dado=" + dado + "}";
    }
}
