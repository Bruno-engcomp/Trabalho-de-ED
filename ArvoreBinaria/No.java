package ArvoreBinaria;

public class No {
    int valor;
    No esquerda;
    No direita;

    public No(int valor)
    {
        this.valor = valor;
        this.esquerda = esquerda;
        this.direita = direita;
    }

    public void preOrdem (No no)
    {
        System.out.println(no.valor + " ");
        preOrdem(no.esquerda);
        preOrdem(no.direita);
    }

    public void posOrdem(No no)
    {
        if(no != null)
        {
            posOrdem(no.esquerda);
            posOrdem(no.direita);
            System.out.println(no.valor + " ");
        }
    }
    public void emOrdem(No no)
    {
        if(no != null)
        {
            emOrdem(no.esquerda);
                System.out.println(no.valor + " ");
            emOrdem(no.direita);
        }
    }
}
