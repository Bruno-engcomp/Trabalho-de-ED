# Atividade Avaliativa - Estrutura de Dados 2025

Este repositório contém a documentação técnica e os algoritmos desenvolvidos para a atividade avaliativa da disciplina de Estrutura de Dados (UFPA). O trabalho aborda conceitos fundamentais de Árvores Binárias (Busca e AVL) e métodos de ordenação eficientes.

## Integrantes do Grupo

* **Allana Kamilla Feitosa da Silva** 
* **Bruno Almeida de Almeida** 
* **Francisco Nicolas Isnard Begot** 

---

## Conteúdo do Trabalho

### 1. Árvores Binárias
* **Conceituação:** Estruturas hierárquicas onde cada nó possui no máximo dois filhos.
* **Operações:** Implementação de lógica de **Inserção** e **Remoção** em Árvores Binárias de Busca (BST).
* **Caminhamentos:**
    * **Pré-ordem:** Raiz -> Esquerda -> Direita.
    * **Em-ordem:** Esquerda -> Raiz -> Direita.
    * **Pós-ordem:** Esquerda -> Direita -> Raiz.
* **Balanceamento AVL:** Estudo do fator de balanceamento ($FB = h_{esq} - h_{dir}$) e rotações (simples e duplas) para manter a árvore balanceada ($O(\log n)$).

### 2. Algoritmos de Ordenação
Análise teórica, implementação e complexidade (Melhor e Pior Caso) dos métodos:
* **Comb Sort:** Uma evolução do Bubble Sort que utiliza um *gap* (fator de encolhimento) para eliminar elementos fora de lugar no final da lista.
* **Quick Sort:** Método baseado em "Dividir e Conquistar" que utiliza um pivô para particionar o array.

---

## Análise de Complexidade

| Algoritmo | Melhor Caso | Pior Caso |
| :--- | :---: | :---: |
| **Árvore BST (Busca)** | $O(\log n)$ | $O(n)$ |
| **Árvore AVL (Busca)** | $O(\log n)$ | $O(\log n)$ |
| **Comb Sort** | $O(n \log n)$ | $O(n^2)$ |
| **Quick Sort** | $O(n \log n)$ | $O(n^2)$ |

---
