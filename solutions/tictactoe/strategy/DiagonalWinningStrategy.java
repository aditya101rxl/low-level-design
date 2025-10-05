package tictactoe.strategy;

import tictactoe.models.Board;
import tictactoe.models.Player;

public class DiagonalWinningStrategy implements WinningStrategy {
    @Override
    public boolean checkWinner(Board board, Player player) {
        // main diagonal
        boolean win = true;
        for(int row=0, col=0; row<board.getSize(); ++row, ++col) {
            if (board.getCell(row, col).getSymbol() != player.getSymbol()) {
                win = false;
                break;
            }
        }
        if (win) return true;
        // anti-diagonal
        win = true;
        for(int row=0, col=board.getSize()-1; col >= 0; ++row, --col) {
            if (board.getCell(row, col).getSymbol() != player.getSymbol()) {
                win = false;
                break;
            }
        }
        return win;
    }
}
