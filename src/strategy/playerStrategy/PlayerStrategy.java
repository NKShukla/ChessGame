package strategy.playerStrategy;

import entities.Board;
import entities.Move;
import enums.Color;

public interface PlayerStrategy {
    public Move next(Board board, Color color);
}
