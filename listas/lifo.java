package listas;

public class lifo {
    private int[] dados;
    private int topo;

    //definir o tamanho da array
    public lifo(int tamanho) {

        dados = new int[tamanho];
        topo = -1; //informa que a pilha esta vazia
    
    }

    public boolean inserir (int valor) {
        if (topo == dados.length -1) {
            return false;
        }
        topo ++;
        dados[topo] = valor;
        return true;
    }

    public int removerTopo() {
        if (topo == -1) // verifica se o topo é igual a -1, se for, a pilha esta vazia
            return -9999;
            int valor = dados[topo];
            topo --;    
            return valor;    
    }

    public void mostrar() {
        for(int i = topo; i >= 0; i--) 
            System.out.println(dados[i]);
    }

    public int vagas() {
        return dados.length - (topo + 1);
    }

    public int cabeca() {
        if (topo == -1) //verifica se a lista esta vazia 
            return -9999; //se estiver, retorna erro
        return dados[topo];
    }
    
}
