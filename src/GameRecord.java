import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class GameRecord {
    private String playerName;
    private String endTime;
    private int correctAnswers;
    private int incorrectAnswers;

    public GameRecord(String playerName, int correctAnswers, int incorrectAnswers) {
        this.playerName = playerName;
        this.correctAnswers = correctAnswers;
        this.incorrectAnswers = incorrectAnswers;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        this.endTime = LocalDateTime.now().format(formatter);
    }

    public String getPlayerName() { return playerName; }
    public String getEndTime() { return endTime; }
    public int getCorrectAnswers() { return correctAnswers; }
    public int getIncorrectAnswers() { return incorrectAnswers; }

    @Override
    public String toString() {
        return "Jugador: " + playerName + " | Fin: " + endTime +
               " | Aciertos: " + correctAnswers + " | Fallos: " + incorrectAnswers;
    }
}
