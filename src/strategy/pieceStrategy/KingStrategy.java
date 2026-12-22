package strategy.pieceStrategy;

import entities.Board;
import entities.Cell;
import entities.Move;

public class KingStrategy implements PieceStrategy {

    @Override
    public boolean validateMove(Board board, Move move) {

        Cell startingCell = move.getStartingCell();
        Cell endingCell = move.getEndingCell();

        int r1 = startingCell.getRow();
        int c1 = startingCell.getCol();
        int r2 = endingCell.getRow();
        int c2 = endingCell.getCol();

        // same row movement
        if(r1 == r2 && Math.abs(c1 - c2) == 1) {
            return true;
        }

        // same col movement
        if(c1 == c2 && Math.abs(r1 - r2) == 1) {
            return true;
        }

        // same diagonal movement
        // 2 -> 0 1 2 3 4 5 6 7
        // 1 -> 0 1 2 3 4 5 6 7
        // 0 -> 0 1 2 3 4 5 6 7

        // (1,3) -> (2,2) or (0,4)
        // (1,3) -> (2,4) or (0,2)

        if(Math.abs(c1 - c2) == 1 && Math.abs(r1 - r2) == 1) {
            return true;
        }

        // no valid move
        System.out.println("Invalid King Move");
        return false;
    }
}
