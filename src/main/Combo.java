package main;

import java.util.ArrayList;
import java.util.List;

public class Combo extends ItemPedido {

    private List<ItemPedido> itens;

    public Combo(String nome) {
        super(nome);
        itens = new ArrayList<>();
    }

    public void adicionar(ItemPedido item) {
        itens.add(item);
    }

    public float getPreco() {

        float total = 0;

        for (ItemPedido item : itens) {
            total += item.getPreco();
        }

        return total;
    }

    public void exibir() {

        System.out.println("Combo: " + nome);

        for (ItemPedido item : itens) {
            item.exibir();
        }

        System.out.println(
                "Total: R$" + getPreco()
        );
    }
}