package main;

import model.Passageiro;

public class SistemaPrincipal {
    public static void main(String[] args) {

        Passageiro passageiro = new Passageiro("Cleber", "12345678904");

        System.out.println(passageiro.getCpf());
        System.out.println(passageiro.getNome());


    }
}