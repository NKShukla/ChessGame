package strategy.pieceStrategy;

import entities.Board;
import entities.Move;

public interface PieceStrategy {
    public boolean validateMove(Board board, Move move);
}
