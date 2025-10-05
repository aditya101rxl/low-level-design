package tictactoe.state;

import tictactoe.Game;
import tictactoe.enums.GameStatus;
import tictactoe.enums.Symbol;
import tictactoe.exceptions.InvalidMoveException;
import tictactoe.models.Player;

public class InProgressState implements GameState {
    @Override
    public void handleMove(Game game, Player player, int row, int col) {
        if (game.getCurrentPlayer() != player) {
            throw new InvalidMoveException("Not your turn!");
        }
        game.getBoard().placeSymbol(row, col, player.getSymbol());
        // check for winner or draw
        if (game.checkWinner(player)) {
            game.setWinner(player);
            game.setStatus((player.getSymbol() == Symbol.X) ? GameStatus.X_WON : GameStatus.O_WON);
            game.setState(new WinnerState());
        } else if (game.getBoard().isFull()) {
            game.setStatus(GameStatus.DRAW);
            game.setState(new DrawState());
        } else {
            game.switchPlayer();
        }
    }
}
