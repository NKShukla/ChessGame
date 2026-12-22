package entities;

import enums.Color;
import enums.PieceType;
import strategy.pieceStrategy.PieceStrategy;

public class Piece {

    private final Color color;
    private final PieceType pieceType;
    private final PieceStrategy pieceStrategy;
    private boolean isAlive;

    public Piece(Color color, PieceType pieceType, PieceStrategy pieceStrategy) {
        this.color = color;
        this.pieceType = pieceType;
        this.pieceStrategy = pieceStrategy;
        this.isAlive = true;
    }

    public Color getColor() {
        return color;
    }

    public PieceType getPieceType() {
        return pieceType;
    }

    public PieceStrategy getPieceStrategy() {
        return pieceStrategy;
    }

    public boolean isAlive() {
        return isAlive;
    }

    public void setAlive(boolean alive) {
        isAlive = alive;
    }

    public boolean validateMove(Board board, Move move) {
        return this.pieceStrategy.validateMove(board, move);
    }
}
