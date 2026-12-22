package strategy.pieceStrategy;

import entities.Board;
import entities.Move;

public class PawnStrategy implements PieceStrategy {

    @Override
    public boolean validateMove(Board board, Move move) {
        // validate the move
        return true;
    }
}
