package strategy.playerStrategy;

import entities.Board;
import entities.Cell;
import entities.Move;
import entities.Piece;
import enums.Color;

import java.util.Scanner;

public class HumanPlayerStrategy implements PlayerStrategy {

    private Scanner scanner;

    public HumanPlayerStrategy(Scanner scanner) {
        this.scanner = scanner;
    }

    public Move next(Board board, Color color) {
        boolean isValid;
        int r1, c1, r2, c2;
        Move move = null;
        Cell[][] grid = board.getGrid();

        do {
            // input from the user the next valid move and return the move
            System.out.print("Input your move (r1c1 r2c2): ");

            int r1c1 = scanner.nextInt();
            int r2c2 = scanner.nextInt();

            // 42 -> 4,2
            r1 = r1c1 / 10 - 1;
            c1 = r1c1 % 10 - 1;
            r2 = r2c2 / 10 - 1;
            c2 = r2c2 % 10 - 1;

            // validate input
            isValid = board.isValid(r1, c1) && board.isValid(r2, c2);
            Cell startingCell = grid[r1][c1];
            Cell endingCell = grid[r2][c2];

            // validate if cell is not occupied by same player
            if(isValid) {
                move = new Move(startingCell, endingCell);
                isValid = move.isValid();
            }

            // validate if starting cell is same player
            if(isValid) {
                isValid = color.getCode().equals(startingCell.getPiece().getColor().getCode());
            }

            // validate the move as per starting piece
            if(isValid) {
                Piece startPiece = startingCell.getPiece();
                isValid = startPiece.validateMove(board, move);
            }

        } while(!isValid);

        return move;
    }
}
