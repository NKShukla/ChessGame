package enums;

public enum PieceType {
    KING("K", "King"),
    QUEEN("Q", "Queen"),
    BISHOP("b", "Bishop"),
    KNIGHT("k", "Knight"),
    ROOK("r", "Rook"),
    PAWN("p", "Pawn");

    final private String code;
    final private String displayValue;

    PieceType(String code, String displayValue) {
        this.code = code;
        this.displayValue = displayValue;
    }

    public String getDisplayValue() {
        return displayValue;
    }

    public String getCode() {
        return code;
    }
}
