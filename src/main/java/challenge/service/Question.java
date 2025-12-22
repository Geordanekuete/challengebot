package challenge.service;

/**
 * Simple data class representing a question and its correct answer.
 */
public class Question {

    private final String text;
    private final String answer;

    public Question(String text, String answer) {
        this.text = text;
        this.answer = answer;
    }

    public String getText() {
        return text;
    }

    public String getAnswer() {
        return answer;
    }
}