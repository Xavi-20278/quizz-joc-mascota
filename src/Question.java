public class Question {
    private String category;
    private String text;
    private Answer[] answers; // Array estático de 3 opciones según el diagrama

    public Question(String category, String text, Answer[] answers) {
        this.category = category;
        this.text = text;
        this.answers = answers;
    }

    public String getCategory() {
        return category;
    }

    public String getText() {
        return text;
    }

    public Answer[] getAnswers() {
        return answers;
    }
}

