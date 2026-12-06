public class Main {
    public static void main(String[] args) {
        QuizEngine engine = new QuizEngine();

        do {
            engine.playGame();
        } while (engine.askPlayAgain());

        engine.showAllStatistics();
    }
}

