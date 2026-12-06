import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.HashSet;
import java.util.Set;

public class QuizTest {
    private QuizEngine engine;
    private QuestionBank bank;

    @BeforeEach
    public void setUp() {
        engine = new QuizEngine();
        bank = new QuestionBank();
    }

    @Test
    public void testValidarRespuestaCorrectaEIncorrecta() {
        Answer[] answers = {
            new Answer('A', "Opción 1", false),
            new Answer('B', "Opción 2", true),
            new Answer('C', "Opción 3", false)
        };
        Question q = new Question("Salud", "Pregunta de prueba", answers);

        assertTrue(engine.checkAnswer(q, 'B'), "La opción B debería ser correcta");
        assertTrue(engine.checkAnswer(q, 'b'), "Debería aceptar minúsculas");
        assertFalse(engine.checkAnswer(q, 'A'), "La opción A debería ser incorrecta");
        assertFalse(engine.checkAnswer(q, 'C'), "La opción C debería ser incorrecta");
    }

    @Test
    public void testCalculoPorcentaje() {
        assertEquals(100.0, engine.calculatePercentage(10, 10), 0.01);
        assertEquals(50.0, engine.calculatePercentage(5, 10), 0.01);
        assertEquals(33.33, engine.calculatePercentage(1, 3), 0.01);
        assertEquals(0.0, engine.calculatePercentage(0, 10), 0.01);
        assertEquals(0.0, engine.calculatePercentage(5, 0), 0.01);
    }

    @Test
    public void testMensajesPorRangoDePorcentaje() {
        assertTrue(engine.getFeedbackMessage(0.0).contains("Ánimo"));
        assertTrue(engine.getFeedbackMessage(33.0).contains("Ánimo"));
        assertTrue(engine.getFeedbackMessage(34.0).contains("Buen intento"));
        assertTrue(engine.getFeedbackMessage(66.0).contains("Buen intento"));
        assertTrue(engine.getFeedbackMessage(67.0).contains("Muy bien"));
        assertTrue(engine.getFeedbackMessage(99.0).contains("Muy bien"));
        assertTrue(engine.getFeedbackMessage(100.0).contains("Perfecto"));
    }

    @Test
    public void testValoresLimiteCantidadPreguntas() {
        assertFalse(engine.isValidQuestionAmount(4), "4 preguntas debe ser inválido");
        assertTrue(engine.isValidQuestionAmount(5), "5 preguntas es el límite inferior válido");
        assertTrue(engine.isValidQuestionAmount(20), "20 preguntas es el límite superior válido");
        assertFalse(engine.isValidQuestionAmount(21), "21 preguntas debe ser inválido");
    }

    @Test
    public void testValidacionEntradaOpcion() {
        assertTrue(engine.isValidAnswerOption("A"));
        assertTrue(engine.isValidAnswerOption(" b "));
        assertTrue(engine.isValidAnswerOption("C"));
        assertFalse(engine.isValidAnswerOption("D"));
        assertFalse(engine.isValidAnswerOption("1"));
        assertFalse(engine.isValidAnswerOption(""));
        assertFalse(engine.isValidAnswerOption(null));
    }

    @Test
    public void testSeleccionAleatoriaSinRepetidos() {
        Question[] selected = bank.getRandomQuestions("Salud", 15);
        assertEquals(15, selected.length, "Debe devolver exactamente 15 preguntas");

        Set<String> textosUnicos = new HashSet<>();
        for (Question q : selected) {
            assertEquals("Salud", q.getCategory(), "Todas deben pertenecer a Salud");
            assertTrue(textosUnicos.add(q.getText()), "No debe haber preguntas repetidas: " + q.getText());
        }
    }
}
