package entities;

public class Cell {

    private final int row;
    private final int col;
    private final String label; // skip for now
    private Piece piece;

    public Cell(int row, int col, String label, Piece piece) {
        this.row = row;
        this.col = col;
        this.label = label;
        this.piece = piece;
    }

    public Cell(int row, int col, String label) {
        this.row = row;
        this.col = col;
        this.label = label;
        this.piece = null;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public String getLabel() {
        return label;
    }

    public Piece getPiece() {
        return piece;
    }

    public void setPiece(Piece piece) {
        this.piece = piece;
    }

    public boolean isOccupied() {
        return this.piece != null;
    }
}
