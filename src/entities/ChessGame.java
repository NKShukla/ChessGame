package entities;

import enums.Color;
import enums.GameState;
import enums.PieceType;
import factory.PieceFactory;
import strategy.pieceStrategy.*;

import static enums.Color.*;
import static enums.PieceType.*;

public class ChessGame {

    private final Board board;
    private final Player player1;
    private final Player player2;
    private GameState gameState;

    public ChessGame(Player player1, Player player2) {
        // create two players
        this.player1 = player1;
        this.player2 = player2;

        // init game state
        this.gameState = GameState.PLAYER1_TURN;

        // create 8 by 8 board - for now size = 8
        Cell[][] grid = new Cell[8][8];
        // create player1 pieces
        createSpecialPieces(grid, 0, "a", player1.getColor());
        createPawnPieces(grid, 1, "b", player1.getColor());

        // create player 2 pieces
        createPawnPieces(grid, 6, "g", player2.getColor());
        createSpecialPieces(grid, 7, "h", player2.getColor());

        // set the remaining pieces
        createRemainingPieces(grid);

        this.board = new Board(grid);
    }

    private void createSpecialPieces(Cell[][] grid, int row, String rowLabel, Color color) {

        for(int col = 0; col < 8; col++) {

            PieceType pieceType = null;
             switch (col) {
                 case 0:
                 case 7:
                     pieceType = ROOK;
                     break;
                 case 1:
                 case 6:
                     pieceType = KNIGHT;
                     break;
                 case 2:
                 case 5:
                     pieceType = BISHOP;
                     break;
                 case 4:
                     pieceType = KING;
                     break;
                 case 3:
                     pieceType = QUEEN;
                    break;
                 default:
                     break;
             }

            Piece piece = PieceFactory.createPiece(pieceType, color);

            grid[row][col] = new Cell(row, col, null, piece);
        }
    }

    private void createPawnPieces(Cell[][] grid, int row, String rowLabel, Color color) {

        for(int col = 0; col < 8; col++) {
            Piece piece = PieceFactory.createPiece(PAWN, color);
            grid[row][col] = new Cell(row, col, null, piece);
        }
    }

    private void createRemainingPieces(Cell[][] grid) {

        for(int row = 2; row < 6; row++) {

            for(int col = 0; col < 8; col++) {
                grid[row][col] = new Cell(row, col, null);
            }
        }

    }

    public void play() {

        do {

            board.printBoard();

            Player currPlayer = null;
            if(gameState == GameState.PLAYER1_TURN) {
                currPlayer = player1;
            } else if (gameState == GameState.PLAYER2_TURN) {
                currPlayer = player2;
            }

            boolean isOppKingAlive = true;
            if(currPlayer != null) {

                // get a valid move
                Move move = currPlayer.next(board);

                Cell endingCell = move.getEndingCell();
                Piece endPiece = endingCell.getPiece() != null ? endingCell.getPiece(): null;
                // mark the ending piece as dead
                if(endPiece != null) {
                    endPiece.setAlive(false);

                    // check if king is killed
                    if(endPiece.getPieceType() == KING) {
                        isOppKingAlive = false;
                    }
                }

                board.updateMove(move);

            }

            // update state
            if(gameState == GameState.PLAYER1_TURN) {
                gameState = isOppKingAlive ? GameState.PLAYER2_TURN: GameState.PLAYER1_WON;
            } else if (gameState == GameState.PLAYER2_TURN) {
                gameState = isOppKingAlive ? GameState.PLAYER1_TURN : GameState.PLAYER2_WON;
            }

        } while(gameState == GameState.PLAYER1_TURN || gameState == GameState.PLAYER2_TURN);

        if(gameState == GameState.PLAYER1_WON) {
            System.out.println(player1.getName() + " won the game!");
        } else if(gameState == GameState.PLAYER2_WON) {
            System.out.println(player2.getName() + " won the game!");
        } else {
            System.out.println("Game Drawn!");
        }
    }
}
