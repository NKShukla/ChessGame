package factory;

import entities.Piece;
import enums.Color;
import enums.PieceType;
import strategy.pieceStrategy.*;

public class PieceFactory {

    public static Piece createPiece(PieceType pieceType, Color color) {

        Piece newPiece;

        switch (pieceType) {
            case KING -> newPiece = new Piece(color, pieceType, new KingStrategy());
            case QUEEN -> newPiece = new Piece(color, pieceType, new QueenStrategy());
            case BISHOP -> newPiece = new Piece(color, pieceType, new BishopStrategy());
            case KNIGHT -> newPiece = new Piece(color, pieceType, new KnightStrategy());
            case ROOK -> newPiece = new Piece(color, pieceType, new RookStrategy());
            case PAWN -> newPiece = new Piece(color, pieceType, new PawnStrategy());
            default -> throw new IllegalArgumentException("Illegal Piece Type");
        }

        return newPiece;
    }
}
