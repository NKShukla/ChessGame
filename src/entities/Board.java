package entities;

public class Board {

    private final int size;
    private final Cell[][] grid;

    public Board(Cell[][] grid) {
        this.grid = grid;
        this.size = this.grid.length;
    }

    public Cell[][] getGrid() {
        return grid;
    }

    public int getSize() {
        return size;
    }

    public boolean isValid(int row, int col) {
        // validate if the move is not out of bound etc
        boolean isValid = row >= 0 && row < size && col >= 0 && col < size;
        if(!isValid) {
            System.out.println("Incorrect input row and col: " + row + "," + col);
        }
        return isValid;
    }

    public void updateMove(Move move) {
        Cell startingCell = move.getStartingCell();
        Cell endingCell = move.getEndingCell();
        Piece startPiece = startingCell.getPiece();
        Piece endPiece = endingCell.getPiece();

        // mark endPiece as dead
        if(endPiece != null){
            endPiece.setAlive(false);
        }

        // update endPiece
        endingCell.setPiece(startPiece);
        // remove startPiece
        startingCell.setPiece(null);
    }

    public void printBoard() {
        // helper to print the board after each move

        for(int r = 0; r < size; r++) {

            System.out.print("Row " + (r+1) + ": ");
            for(int c = 0; c < size; c++) {
                Cell cell = getGrid()[r][c];
                Piece piece = cell.getPiece();
                System.out.print(piece == null ? "_ ": piece.getPieceType().getCode() + " ");
            }
            System.out.println();

        }

    }
}
