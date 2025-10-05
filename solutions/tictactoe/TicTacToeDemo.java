package tictactoe;

import tictactoe.enums.Symbol;
import tictactoe.models.Player;

public class TicTacToeDemo {
    public static void main(String[] args) {
        TicTacToeSystem system = TicTacToeSystem.getInstance();
        Player alice = new Player("Alice", Symbol.X);
        Player bob = new Player("Bob", Symbol.O);

        System.out.println("----GAME:1---Alice-Vs-Bob---");
        system.createGame(alice, bob);
        system.printBoard();

        system.makeMove(alice, 0, 0);
        system.makeMove(bob, 0, 1);
        system.makeMove(alice, 1, 1);
        system.makeMove(bob, 0, 2);
        system.makeMove(alice, 2, 2);

        system.printScoreboard();
    }
}
