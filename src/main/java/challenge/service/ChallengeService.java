package challenge.service;

import java.util.ArrayList;
import java.util.List;

public class ChallengeService {

    private final List<Question> questions = new ArrayList<>();

    public ChallengeService() {
        questions.add(new Question("What is 2 + 2?", "4"));
        questions.add(new Question("What is the capital of France?", "Paris"));
        questions.add(new Question("Java keyword for inheritance?", "extends"));
    }

    public Question getQuestion(int index) {
        return questions.get(index);
    }

    public int getTotalQuestions() {
        return questions.size();
    }
}