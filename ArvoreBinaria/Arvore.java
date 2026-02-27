package ArvoreBinaria;

public class Arvore {

    public void inserir (No node, int valor)
    {
        //verifica se a árvore já foi criada
        if (node != null) {
            //Verifica se o valor a ser inserido é menor que o nodo corrente da árvore, se sim vai para subárvore esquerda
            if (valor < node.valor) {
                //Se tiver elemento no nodo esquerdo continua a busca
                if (node.esquerda != null) {
                    inserir(node.esquerda, valor);
                } else {
                    //Se nodo esquerdo vazio insere o novo nodo aqui
                    System.out.println("  Inserindo " + valor + " a esquerda de " + node.valor);
                    node.esquerda = new No(valor);
                }
                //Verifica se o valor a ser inserido é maior que o nodo corrente da árvore, se sim vai para subárvore direita
            } else if (valor > node.valor) {
                //Se tiver elemento no nodo direito continua a busca
                if (node.direita != null) {
                    inserir(node.direita, valor);
                } else {
                    //Se nodo direito vazio insere o novo nodo aqui
                    System.out.println("  Inserindo " + valor + " a direita de " + node.valor);
                    node.direita = new No(valor);
                }
            }
        }
    }

    public No remover(No node, int valor)
    {
        //verifica se a árvore já foi criada
        if(node == null) {return null;}
        //Verifica se o valor a ser removido é menor que o nodo corrente da árvore
        if(valor < node.valor)
        {
            node.esquerda = remover(node.esquerda, valor);
        }
        else if (valor > node.valor)
        {
            //Verifica se o valor a ser removido é maior que o nodo corrente da árvore
            node.direita = remover(node.direita, valor);
        }

        else
        {
            if(node.esquerda == null && node.direita == null)
                return null;
            if(node.esquerda == null)
                return node.direita;
            if(node.direita == null)
                return node.esquerda;

            No menor = encontrarMenor (node.direita);
            node.valor = menor.valor;
            node.direita = remover(node.direita, menor.valor);
        }


         return node;
    }

    private No encontrarMenor(No node) {
        while (node.esquerda != null) {
            node = node.esquerda;
        }
        return node;
    }

}
