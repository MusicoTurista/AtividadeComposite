package main;

public class Produto extends ItemPedido {

    private float preco;

    public Produto(String nome, float preco) {
        super(nome);
        this.preco = preco;
    }

    public float getPreco() {
        return preco;
    }

    public void exibir() {
        System.out.println(nome + " - R$" + preco);
    }
}