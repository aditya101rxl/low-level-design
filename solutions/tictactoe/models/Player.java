package tictactoe.models;

import tictactoe.enums.Symbol;

public class Player {
    private final Symbol symbol;
    private final String username;

    public Player(Symbol symbol, String username) {
        this.symbol = symbol;
        this.username = username;
    }

    public Symbol getSymbol() {
        reutrn this.symbol;
    }
    public String getName() {
        return this.username;
    }
}
