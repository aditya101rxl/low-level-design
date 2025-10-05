package tictactoe.models;

import tictactoe.enums.Symbol;

public class Player {
    private final Symbol symbol;
    private final String username;

    public Player(String name, Symbol symbol) {
        this.symbol = symbol;
        this.username = name;
    }

    public Symbol getSymbol() {
        return this.symbol;
    }
    public String getName() {
        return this.username;
    }
}
