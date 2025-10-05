package tictactoe.models;

import tictactoe.enums.Symbol;
import tictactoe.exceptions.InvalidBoardException;
import tictactoe.exceptions.InvalidMoveException;

public class Board {
    private final int size;
    private final Cell[][] board;
    private int moveCount;

    public Board() throws InvalidBoardException {
        this(3);
    }

    public Board(int size) {
        if (size < 3 || size > 10) {
            throw new InvalidBoardException("Invalid Board: board size must be >= 3 and <= 10.");
        }
        this.moveCount = 0;
        this.size = size;
        this.board = new Cell[size][size];
        this.initializeBoard();
    }

    private void initializeBoard() {
        for(int i=0; i<this.size; ++i) {
            for(int j=0; j<this.size; ++j) {
                this.board[i][j] = new Cell();
            }
        }
    }

    public boolean placeSymbol(int row, int col, Symbol symbol) {
        if (!isValidPosition(row, col)) {
            throw new InvalidMoveException("Invalid Position: out of bounds.");
        }
        if (board[row][col].getSymbol() != Symbol.EMPTY) {
            throw new InvalidMoveException("Invalid Position: cell is already occupied.");
        }
        board[row][col].setSymbol(symbol);
        this.moveCount++;
        return true;
    }

    public void printBoard() {
        for(int i=0; i<size; ++i) System.out.print("~");
        System.out.println();

        for(int i=0; i<size; ++i) {
            for(int j=0; j<size; ++j) {
                Symbol symbol = board[i][j].getSymbol();
                System.out.print(symbol.getChar());
            }
            System.out.println();
        }

        for(int i=0; i<size; ++i) System.out.print("~");
        System.out.println();
    }

    public Cell getCell(int row, int col) {
        if (!isValidPosition(row, col)) {
            return null;
        }
        return board[row][col];
    }

    public boolean isFull() {
        return moveCount == size*size;
    }

    private boolean isValidPosition(int row, int col) {
        return (row >= 0 && row < size && col >= 0 && col < size);
    }

    public int getSize() {
        return size;
    }

    public int getMoveCount() {
        return moveCount;
    }
}
