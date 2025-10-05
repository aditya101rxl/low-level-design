package tictactoe;

import tictactoe.enums.GameStatus;
import tictactoe.exceptions.InvalidMoveException;
import tictactoe.models.Player;
import tictactoe.observer.Scoreboard;

public class TicTacToeSystem {
    private static volatile TicTacToeSystem instance;
    private Game game;
    private final Scoreboard scoreboard;

    private TicTacToeSystem() {
        this.scoreboard = new Scoreboard();
    }

    public static synchronized TicTacToeSystem getInstance() {
        if (instance == null) {
            instance = new TicTacToeSystem();
        }
        return instance;
    }

    public void createGame(Player player1, Player player2) {
        this.game = new Game(player1, player2);
        this.game.addObserver(scoreboard);
        System.out.println("Game started btw " + player1.getName() + "(" + player1.getSymbol().getChar() + ") and " + player2.getName() + "(" + player2.getSymbol().getChar() + ").");
    }

    public boolean makeMove(Player player, int row, int col) {
        if (game == null) {
            System.out.println("No game in progress. Please create new GAME first.");
            return false;
        }
        try {
            System.out.println(player.getName() + " plays at (" + row + ", " + col + ").");
            this.game.makeMove(player, row, col);
            printBoard();
            // System.out.println("Game status: " + game.getStatus());
            if (game.getWinner() != null) {
                System.out.println("Winner: " + game.getWinner().getName());
            }
        } catch (InvalidMoveException e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
        return true;
    }

    public void printBoard() {
        game.getBoard().printBoard();
    }

    public void printScoreboard() {
        scoreboard.printScores();
    }

    public boolean isGameOver() {
        return (game.getStatus() != GameStatus.IN_PROGRESS);
    }

    public Player getCurrentPlayer() { return game.getCurrentPlayer(); }
}
