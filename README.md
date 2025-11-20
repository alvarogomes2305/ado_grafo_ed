# 🗺️ Trajeto de Bairro — ADO de Estrutura de Dados

Projeto desenvolvido para a ADO da disciplina **Estrutura de Dados**, aplicando conceitos de **Teoria dos Grafos** para simular rotas dentro do bairro **Jardim Taquaral (Santo Amaro — SP)**.

O mapa foi transformado em um **grafo ponderado**, onde cada ponto do bairro virou um vértice, e cada rua com distância virou uma aresta com peso.

  ---

## 🚀 Funcionalidades

O programa funciona no console e permite:

### ➤ Entradas
- Informar **ponto inicial** (ex.: `A`)
- Informar **ponto final** (ex.: `P`)

### ➤ Resultados exibidos
- **Menor caminho** usando o algoritmo de Dijkstra
- **Distância total** do trajeto
- **Rota alternativa** (segundo menor caminho), se existir
- Mensagens claras caso o ponto não exista ou não haja caminho

  ---

## 🧠 Tecnologias e Conceitos
- Java (JDK 17+)
- Algoritmo de Dijkstra
- Grafos ponderados
- Lista de adjacência
- PriorityQueue
- Classes genéricas


  ---

## 📌 Exemplo de Execução
- Digite o ponto inicial: A 
- Digite o ponto final: P

- Menor caminho encontrado:
  A → C → F → H → P/
Distância total: 870 metros

- Rota alternativa:
  A → B → E → H → P /
Distância total: 940 metros

  ---

## 🗺️ Como o Grafo Representa o Bairro
Cada ponto do bairro virou um vértice (`A`, `B`, `C`...).  
Cada rua virou uma aresta com peso (distância em metros).

Exemplo ilustrativo:

- A --120m--> C
- C --200m--> F
- F --150m--> H
- H --400m--> P

  ---

## ▶️ Como Executar

### 1. Compilar
javac -d out src/org/example/*.java

### 2. Rodar
java -cp out org.example.Main

  ---

## 🎯 Objetivo Educacional

Este projeto reforça habilidades de:
- Construção de grafos na prática
- Implementação do algoritmo de Dijkstra
- Manipulação de listas, objetos e estruturas
- Modelagem de problemas reais com Estrutura de Dados

  ---

## 🤝 Melhorias Futuras
- Interface gráfica com JavaFX
- Visualização do grafo
- Mais pontos e rotas no mapa
- Múltiplos caminhos alternativos




