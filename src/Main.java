import entities.ChessGame;
import entities.Player;
import enums.Color;
import strategy.playerStrategy.HumanPlayerStrategy;

void main() {

    Scanner scanner = new Scanner(System.in);
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    Player player1 = new Player("Naval", Color.WHITE, new HumanPlayerStrategy(scanner));
    Player player2 = new Player("Palak", Color.BLACK, new HumanPlayerStrategy(scanner));
    ChessGame chessGame = new ChessGame(player1, player2);
    chessGame.play();
}
