package org.example;

import java.util.List;

public class ResultadoCaminho<T> {

    // Lista usada para guardar o trajeto final encontrado no grafo
    private final List<T> caminho;

    // Distância total associada ao trajeto acima
    private final int distancia;

    // Construtor recebe o caminho já montado e o valor total da distância
    public ResultadoCaminho(List<T> caminho, int distancia) {
        this.caminho = caminho;
        this.distancia = distancia;
    }

    // Devolve o trajeto que foi calculado
    public List<T> getCaminho() {
        return caminho;
    }

    // Retorna a distância acumulada do percurso
    public int getDistancia() {
        return distancia;
    }
}
