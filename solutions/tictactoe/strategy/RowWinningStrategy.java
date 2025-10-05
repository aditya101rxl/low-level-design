package tictactoe.strategy;

import tictactoe.models.Board;
import tictactoe.models.Player;

public class RowWinningStrategy implements WinningStrategy {
    @Override
    public boolean checkWinner(Board board, Player player) {
        for(int row=0; row<board.getSize(); ++row) {
            boolean win = true;
            for(int col=0; col<board.getSize(); ++col) {
                if (board.getCell(row, col).getSymbol() != player.getSymbol()) {
                    win = false;
                    break;
                }
            }
            if (win) return true;
        }
        return false;
    }
}
