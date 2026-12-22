package enums;

public enum Color {
    WHITE("W", "White"),
    BLACK("B", "Black");

    final private String code;
    final private String displayValue;

    Color(String code, String displayValue) {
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
