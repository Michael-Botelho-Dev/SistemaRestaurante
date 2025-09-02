package br.com.restaurante.view;

import br.com.restaurante.model.Bebida;
import br.com.restaurante.model.PratoQuente;

public class Main {

    public static void main(String[] args) {
        Bebida bebida = new Bebida("Suco de Laranja", "Água, laranja, açúcar, gelo", 7.85, 500);
        System.out.println("Bebida");
        System.out.print("A bebida informada foi " + bebida.getNome());
        System.out.print(", é composta por " + bebida.getIngredientes());
        System.out.print(", custa R$" + bebida.getPreco());
        System.out.print(" e seu tamanho é de " + bebida.getQuantidade() + "ml");
        System.out.println(bebida.getResumo());

        PratoQuente prato = new PratoQuente();
        prato.setNome("Omelete");
        prato.setIngredientes("Ovo, tomate, cebola e queijo");
        prato.setPreco(20);
        prato.setServe(2);
        System.out.println("Prato");
        System.out.println("O prato informado foi" + prato.getNome());
        System.out.println(", é composto por " + prato.getIngredientes());
        System.out.println(", custa R$" + prato.getPreco());
        System.out.println(", e serve "+ prato.getServe() + " pessoas");
        System.out.println(prato.getResumo());

    }

}