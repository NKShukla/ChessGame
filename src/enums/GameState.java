package enums;

public enum GameState {
    PLAYER1_TURN("P1T", "Player 1 Turn"),
    PLAYER2_TURN("P2T", "Player 2 Turn"),
    PLAYER1_WON("P1W", "Player 1 Won"),
    PLAYER2_WON("P2W", "Player 2 Won"),
    DRAW("D", "Draw");

    final private String code;
    final private String displayValue;

    GameState(String code, String displayValue) {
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
