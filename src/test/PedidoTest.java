package test;

import main.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PedidoTest {
    @Test
    void deveCalcularPrecoCombo() {

        Produto hamburguer = new Produto("Hambúrguer", 20);

        Produto batata = new Produto("Batata", 10);

        Combo combo = new Combo("Combo");

        combo.adicionar(hamburguer);
        combo.adicionar(batata);

        assertEquals(30, combo.getPreco());
    }
}
