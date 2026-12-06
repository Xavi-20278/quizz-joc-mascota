import java.util.ArrayList;
import java.util.Scanner;

public class Old_QuizEngine {
    // Mensajes finales configurables (fáciles de modificar en el futuro)
    private static final String MSG_0_33 = "¡Ánimo! Todavía tienes mucho que aprender sobre el cuidado y adopción responsable de mascotas.";
    private static final String MSG_34_66 = "¡Buen intento! Vas por buen camino, pero aún puedes mejorar tus conocimientos sobre mascotas.";
    private static final String MSG_67_99 = "¡Muy bien! Demuestras un gran compromiso y conocimiento sobre el bienestar animal.";
    private static final String MSG_100 = "¡Perfecto! Eres todo un experto en tenencia responsable y adopción de mascotas.";

    private QuestionBank questionBank;
    private ArrayList<GameRecord> gameHistory;
    private Scanner scanner;

    public Old_QuizEngine() {
        // Carga la matriz estática de preguntas al iniciar el sistema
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

        // Selección de categoría (Salud o Adopción)
        String category = selectCategory();

        // Selección de cantidad de preguntas (entre 5 y 20)
        int numQuestions = selectQuestionAmount();

        // Obtener preguntas aleatorias sin repetir
        Question[] selectedQuestions = questionBank.getRandomQuestions(category, numQuestions);

        int correctCount = 0;
        int incorrectCount = 0;

        // Bucle principal de preguntas
        for (int i = 0; i < selectedQuestions.length; i++) {
            Question current = selectedQuestions[i];
            System.out.println("\nPregunta " + (i + 1) + " de " + selectedQuestions.length + " [" + current.getCategory() + "]:");
            System.out.println(current.getText());

            Answer[] options = current.getAnswers();
            for (Answer ans : options) {
                System.out.println(ans.getLabel() + ") " + ans.getText());
            }

            char userChoice = readValidAnswer();
            boolean isHit = false;
            String correctAnswerText = "";

            for (Answer ans : options) {
                if (ans.isCorrect()) {
                    correctAnswerText = ans.getLabel() + ") " + ans.getText();
                    if (ans.getLabel() == userChoice) {
                        isHit = true;
                    }
                }
            }

            if (isHit) {
                correctCount++;
                System.out.println("¡Correcto!");
            } else {
                incorrectCount++;
                System.out.println("Incorrecto. La respuesta correcta era: " + correctAnswerText);
            }
        }

        // Cálculo de porcentaje con 2 decimales
        double percentage = ((double) correctCount / selectedQuestions.length) * 100.0;

        System.out.println("\n=== RESULTADOS DE LA PARTIDA ===");
        System.out.println("Respuestas correctas: " + correctCount);
        System.out.println("Respuestas incorrectas: " + incorrectCount);
        System.out.printf("Porcentaje de aciertos: %.2f%%\n", percentage);
        System.out.println(getFeedbackMessage(percentage));

        // Guardar partida en el ArrayList
        gameHistory.add(new GameRecord(playerName, correctCount, incorrectCount));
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
                if (amount >= 5 && amount <= 20) {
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
            String input = scanner.nextLine().trim().toUpperCase();
            if (input.length() == 1 && (input.charAt(0) == 'A' || input.charAt(0) == 'B' || input.charAt(0) == 'C')) {
                return input.charAt(0);
            }
            System.out.println("Error: Entrada no válida. Solo se permite A, B o C.");
        }
    }

    private String getFeedbackMessage(double percentage) {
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

