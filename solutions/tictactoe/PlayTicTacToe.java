package tictactoe;

import java.util.Scanner;
import tictactoe.enums.Symbol;
import tictactoe.models.Player;

public class PlayTicTacToe {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TicTacToeSystem system = TicTacToeSystem.getInstance();

        Player alice = new Player("Alice", Symbol.X);
        Player bob = new Player("Bob", Symbol.O);

        while(true) {
            System.out.println("Enter 1 to play and 0 to exit.");
            int play = scanner.nextInt();
            if (play == 0) break;
            system.createGame(alice, bob);
            system.printBoard();
            while(!system.isGameOver()) {
                boolean isValidMove;
                do { 
                    System.out.println(system.getCurrentPlayer().getName() + " turn. (Enter position x y)");
                    int row = scanner.nextInt();
                    int col = scanner.nextInt();
                    isValidMove = system.makeMove(system.getCurrentPlayer(), row, col);
                } while (!isValidMove);
            }
        }
    }
}
