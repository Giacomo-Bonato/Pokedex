package org.example;

public class Pokemon {
    public int index;
    public String nome;
    public String tipo1;
    public String tipo2;
    public int HP;
    public String abilita;

    public Pokemon(String nome, int index, String tipo1, String tipo2, int HP, String abilita) {
        this.nome = nome;
        this.index = index;
        this.tipo1 = tipo1;
        this.tipo2 = tipo2;
        this.HP = HP;
        this.abilita = abilita;
    }

    public Pokemon() {
        index = 0;
        nome = "";
        tipo1 = "";
        tipo2 = "";
        HP = 0;
        abilita = "";
    }
}
