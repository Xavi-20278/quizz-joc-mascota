import java.util.ArrayList;
import java.util.Scanner;

public class QuizEngine {
    // Mensajes finales configurables
    private static final String MSG_0_33 = "¡Ánimo! Todavía tienes mucho que aprender sobre el cuidado y adopción responsable de mascotas.";
    private static final String MSG_34_66 = "¡Buen intento! Vas por buen camino, pero aún puedes mejorar tus conocimientos sobre mascotas.";
    private static final String MSG_67_99 = "¡Muy bien! Demuestras un gran compromiso y conocimiento sobre el bienestar animal.";
    private static final String MSG_100 = "¡Perfecto! Eres todo un experto en tenencia responsable y adopción de mascotas.";

    // Reglas de expansiones
    private static final int MAX_CONSECUTIVE_FAILS = 3;
    private static final int STREAK_FOR_BONUS = 3;

    private QuestionBank questionBank;
    private ArrayList<GameRecord> gameHistory;
    private Scanner scanner;

    public QuizEngine() {
        this.questionBank = new QuestionBank();
        this.gameHistory = new ArrayList<>();
        this.scanner = new Scanner(System.in);
    }

    public void playGame() {
        System.out.println("\n=== BIENVENIDO AL QUIZ DE TENENCIA RESPONSABLE DE MASCOTAS ===");
        System.out.print("Introduce tu nombre de usuario: ");
        String playerName = scanner.nextLine().trim();
        while (playerName.isEmpty()) {
            System.out.print("El nombre no puede estar vacío. Introduce tu nombre: ");
            playerName = scanner.nextLine().trim();
        }

        String category = selectCategory();
        int numQuestions = selectQuestionAmount();
        Question[] selectedQuestions = questionBank.getRandomQuestions(category, numQuestions);

        int correctCount = 0;
        int incorrectCount = 0;
        int consecutiveFails = 0;
        int currentStreak = 0;
        int bonusPoints = 0;
        boolean gameOverByFails = false;

        for (int i = 0; i < selectedQuestions.length; i++) {
            Question current = selectedQuestions[i];
            System.out.println("\nPregunta " + (i + 1) + " de " + selectedQuestions.length + " [" + current.getCategory() + "]:");
            System.out.println(current.getText());

            Answer[] options = current.getAnswers();
            for (Answer ans : options) {
                System.out.println(ans.getLabel() + ") " + ans.getText());
            }

            char userChoice = readValidAnswer();
            boolean isHit = checkAnswer(current, userChoice);
            String correctAnswerText = getCorrectAnswerText(current);

            if (isHit) {
                correctCount++;
                consecutiveFails = 0; // Reinicia contador de fallos seguidos
                currentStreak++;      // Aumenta racha de aciertos
                System.out.println("¡Correcto! (Racha actual: " + currentStreak + ")");

                if (currentStreak % STREAK_FOR_BONUS == 0) {
                    bonusPoints++;
                    System.out.println("¡BONUS POR RACHA! Has encadenado " + STREAK_FOR_BONUS + " aciertos seguidos (+1 punto extra).");
                }
            } else {
                incorrectCount++;
                consecutiveFails++;
                currentStreak = 0;    // Reinicia la racha de aciertos
                System.out.println("Incorrecto. La respuesta correcta era: " + correctAnswerText);
                System.out.println("Fallos seguidos: " + consecutiveFails + "/" + MAX_CONSECUTIVE_FAILS);

                if (consecutiveFails >= MAX_CONSECUTIVE_FAILS) {
                    gameOverByFails = true;
                    System.out.println("\n*** GAME OVER: Has cometido " + MAX_CONSECUTIVE_FAILS + " fallos seguidos. La partida termina aquí. ***");
                    break;
                }
            }
        }

        // Cálculo de porcentaje sobre el total de preguntas configuradas en la partida
        double percentage = calculatePercentage(correctCount, selectedQuestions.length);
        int totalScore = correctCount + bonusPoints;

        System.out.println("\n=== RESULTADOS DE LA PARTIDA ===");
        if (gameOverByFails) {
            System.out.println("Estado: Partida interrumpida por 3 fallos consecutivos.");
        }
        System.out.println("Respuestas correctas: " + correctCount);
        System.out.println("Respuestas incorrectas: " + incorrectCount);
        System.out.println("Puntos extra por racha: +" + bonusPoints + " (Puntuación total: " + totalScore + ")");
        System.out.printf("Porcentaje de aciertos: %.2f%%\n", percentage);
        System.out.println(getFeedbackMessage(percentage));

        // Guardar partida en el ArrayList
        gameHistory.add(new GameRecord(playerName, correctCount, incorrectCount));
    }

    // Métodos públicos auxiliares (útiles también para las pruebas unitarias JUnit)
    public boolean checkAnswer(Question question, char userChoice) {
        char normalized = Character.toUpperCase(userChoice);
        for (Answer ans : question.getAnswers()) {
            if (ans.isCorrect() && ans.getLabel() == normalized) {
                return true;
            }
        }
        return false;
    }

    public double calculatePercentage(int correctCount, int totalQuestions) {
        if (totalQuestions <= 0) {
            return 0.0;
        }
        return ((double) correctCount / totalQuestions) * 100.0;
    }

    public String getFeedbackMessage(double percentage) {
        if (percentage == 100.0) {
            return MSG_100;
        } else if (percentage >= 67.0) {
            return MSG_67_99;
        } else if (percentage >= 34.0) {
            return MSG_34_66;
        } else {
            return MSG_0_33;
        }
    }

    public boolean isValidQuestionAmount(int amount) {
        return amount >= 5 && amount <= 20;
    }

    public boolean isValidAnswerOption(String input) {
        if (input == null) return false;
        String clean = input.trim().toUpperCase();
        return clean.length() == 1 && (clean.charAt(0) == 'A' || clean.charAt(0) == 'B' || clean.charAt(0) == 'C');
    }

    private String getCorrectAnswerText(Question question) {
        for (Answer ans : question.getAnswers()) {
            if (ans.isCorrect()) {
                return ans.getLabel() + ") " + ans.getText();
            }
        }
        return "";
    }

    private String selectCategory() {
        while (true) {
            System.out.println("\nElige una categoría:");
            System.out.println("1. Salud");
            System.out.println("2. Adopción");
            System.out.print("Opción (1 o 2): ");
            String input = scanner.nextLine().trim();

            if (input.equals("1") || input.equalsIgnoreCase("Salud")) {
                return "Salud";
            } else if (input.equals("2") || input.equalsIgnoreCase("Adopción") || input.equalsIgnoreCase("Adopcion")) {
                return "Adopción";
            } else {
                System.out.println("Error: Categoría no válida. Escribe 1 o 2.");
            }
        }
    }

    private int selectQuestionAmount() {
        while (true) {
            System.out.print("\n¿Cuántas preguntas deseas responder? (Mínimo 5, máximo 20): ");
            String input = scanner.nextLine().trim();
            try {
                int amount = Integer.parseInt(input);
                if (isValidQuestionAmount(amount)) {
                    return amount;
                } else {
                    System.out.println("Error: Debes introducir un número entre 5 y 20.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Por favor, introduce un número válido.");
            }
        }
    }

    private char readValidAnswer() {
        while (true) {
            System.out.print("Tu respuesta (A, B o C): ");
            String input = scanner.nextLine();
            if (isValidAnswerOption(input)) {
                return input.trim().toUpperCase().charAt(0);
            }
            System.out.println("Error: Entrada no válida. Solo se permite A, B o C.");
        }
    }

    public boolean askPlayAgain() {
        while (true) {
            System.out.print("\n¿Deseas volver a jugar? (S/N): ");
            String input = scanner.nextLine().trim().toUpperCase();
            if (input.equals("S") || input.equals("SI") || input.equals("SÍ")) {
                return true;
            } else if (input.equals("N") || input.equals("NO")) {
                return false;
            }
            System.out.println("Error: Responde con S (Sí) o N (No).");
        }
    }

    public void showAllStatistics() {
        System.out.println("\n==========================================");
        System.out.println("   ESTADÍSTICAS DE TODAS LAS PARTIDAS");
        System.out.println("==========================================");
        for (GameRecord record : gameHistory) {
            System.out.println(record.toString());
        }
        System.out.println("¡Gracias por jugar!");
    }
}
