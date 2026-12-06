public class Answer {
    private char label;
    private String text;
    private boolean isCorrect;

    public Answer(char label, String text, boolean isCorrect) {
        this.label = label;
        this.text = text;
        this.isCorrect = isCorrect;
    }

    public char getLabel() {
        return label;
    }

    public String getText() {
        return text;
    }

    public boolean isCorrect() {
        return isCorrect;
    }
}
