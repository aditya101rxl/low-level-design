package tictactoe;

import java.util.List;
import tictactoe.enums.GameStatus;
import tictactoe.models.Board;
import tictactoe.models.Player;
import tictactoe.observer.GameSubject;
import tictactoe.state.GameState;
import tictactoe.state.InProgressState;
import tictactoe.strategy.ColumnWinningStrategy;
import tictactoe.strategy.DiagonalWinningStrategy;
import tictactoe.strategy.RowWinningStrategy;
import tictactoe.strategy.WinningStrategy;

public class Game extends GameSubject {
    private final Board board;
    private final Player player1;
    private final Player player2;
    private final List<WinningStrategy> winningStrategies;
    private Player currentPlayer;
    private Player winner;
    private GameState state;
    private GameStatus status;

    public Game(Player player1, Player player2) {
        this.board = new Board(3);
        this.player1 = player1;
        this.player2 = player2;
        winningStrategies = List.of(
            new RowWinningStrategy(),
            new ColumnWinningStrategy(),
            new DiagonalWinningStrategy()
        );
        currentPlayer = player1;
        winner = null;
        this.state = new InProgressState();
        this.status = GameStatus.IN_PROGRESS;
    }

    public void switchPlayer() {
        this.currentPlayer = (currentPlayer == player1) ? player2 : player1;
    }

    public void makeMove(Player player, int row, int col) {
        state.handleMove(this, player, row, col);
    }

    public boolean checkWinner(Player player) {
        for (WinningStrategy strategy:winningStrategies) {
            if (strategy.checkWinner(board, player)) return true;
        }
        return false;
    }

    public void setWinner(Player winner) {
        this.winner = winner;
    }

    public void setStatus(GameStatus status) {
        this.status = status;
        if (status != GameStatus.IN_PROGRESS) {
            notifyObservers();
        }
    }

    public void setState(GameState state) {
        this.state = state;
    }

    public Board getBoard() { return board; }
    public Player getWinner() { return winner; }
    public Player getCurrentPlayer() { return currentPlayer; }
    public GameStatus getStatus() { return status; }
}
