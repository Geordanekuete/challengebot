package challenge.service;

import java.util.ArrayList;
import java.util.List;

/**
 * ChallengeService stores all questions and provides
 * methods to retrieve them and check user answers.
 */
public class ChallengeService {

    private final List<Question> questions = new ArrayList<>();

    public ChallengeService() {
        loadQuestions();
    }

    private void loadQuestions() {
        // TODO: You can add more questions later
        questions.add(new Question("What is 2 + 2?", "4"));
        questions.add(new Question("What is the capital of France?", "Paris"));
        questions.add(new Question("Java keyword for inheritance?", "extends"));
    }

    public int getTotalQuestions() {
        return questions.size();
    }

    public Question getQuestion(int index) {
        return questions.get(index);
    }

    public boolean isCorrectAnswer(int index, String userAnswer) {
        String correct = questions.get(index).getAnswer();
        return correct.equalsIgnoreCase(userAnswer.trim());
    }
}