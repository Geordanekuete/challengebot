package challenge.service;

import java.util.ArrayList;
import java.util.List;

/**
 * Provides the list of questions and answers for the quiz.
 */
public class ChallengeService {

    private final List<Question> questions = new ArrayList<>();

    public ChallengeService() {
        questions.add(new Question("What is 2 + 2?", "4"));
        questions.add(new Question("What is the capital of France?", "Paris"));
        questions.add(new Question("Java keyword for inheritance?", "extends"));
    }

    /**
     * Returns the question object at the given index.
     */
    public Question getQuestion(int index) {
        return questions.get(index);
    }

    /**
     * Returns the total number of questions.
     */
    public int getTotalQuestions() {
        return questions.size();
    }

    /**
     * Returns all question texts.
     */
    public List<String> getQuestions() {
        return questions.stream()
                .map(Question::getQuestion)

                .toList();
    }

    /**
     * Returns all answers.
     */
    public List<String> getAnswers() {
        return questions.stream()
                .map(Question::getAnswer)
                .toList();
    }
}