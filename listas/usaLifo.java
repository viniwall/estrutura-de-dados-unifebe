package listas;
import java.util.Scanner;

public class usaLifo {

    public void main(String[] args) {
        Scanner s = new Scanner(System.in);
        
        System.out.println("Informe o tamanho da lista");
        
        int tamanho = s.nextInt();

        lifo lista = new lifo(tamanho);

        int opcao, valor;

        do  {
            System.out.println("Sistema de pilha lifo");
            System.out.println("1 inserir");
            System.out.println("2 retirar");
            System.out.println("3 mostrar");
            System.out.println("4 vagas");
            System.out.println("5 cabeca");
            System.out.println("9 sair");
            System.out.println("Escolha uma opção");

            opcao = s.nextInt();
            switch (opcao) {
                case 1:
                    System.out.println("informe o valor inserido");
                    valor = s.nextInt();
                    if (lista.inserir(valor)) {
                        System.out.println("valor inserido com sucesso");
                    } else {
                        System.out.println("lista cheia");
                    }
                    break;
                case 2:
                    valor = lista.removerTopo();
                    if (valor == -9999) {
                        System.out.println("lista vazia");
                    }else {
                        System.out.println("valor removido: " + valor);
                        
                    }
                    break;
                case 3:
                    lista.mostrar();
                    break;
                case 4:
                    System.out.println("Vagas: " + lista.vagas());
                    break;
                case 5:
                    valor = lista.cabeca();
                    if (valor == -9999) {
                        System.out.println("lista vazia");
                    } else {
                        System.out.println("topo: " + valor);
                    }
                    break;
                case 9: 
                    System.out.println("sair");
                   break;
                
            } 
        }

    }
}
