package org.example;

import java.util.List;

public record PokemonResponse(int id, String name, List<TypeSlot> types) {
    public record TypeSlot(int slot, TypeInfo type) {}
    public record TypeInfo(String name) {}
}