package entities;

import enums.Color;

import java.util.Optional;

public class Move {
    private final Cell startingCell;
    private final Cell endingCell;

    public Move(Cell startingCell, Cell endingCell) {
        this.startingCell = startingCell;
        this.endingCell = endingCell;
    }

    public Cell getStartingCell() {
        return startingCell;
    }

    public Cell getEndingCell() {
        return endingCell;
    }

    public boolean isValid() {
        // validate if ending cell is not already occupied with the same color piece
        Piece startPiece = this.getStartingCell().getPiece();
        Piece endPiece = this.getEndingCell().getPiece();

        Color startColor = startPiece != null ? startPiece.getColor(): null;
        Color endColor = endPiece != null ? endPiece.getColor(): null;

        boolean isValid = startColor != null && startColor != endColor;
        if(!isValid) {
            System.out.println("Either Starting Cell has no piece, or the ending cell has same color piece.");
        }
        return isValid;
    }
}
