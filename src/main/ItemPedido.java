package main;

public abstract class ItemPedido {

    protected String nome;

    public ItemPedido(String nome) {
        this.nome = nome;
    }

    public abstract float getPreco();

    public abstract void exibir();
}