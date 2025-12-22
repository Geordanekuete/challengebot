package challenge.logic;

import challenge.service.ChallengeService;
import challenge.service.Question;

/**
 * DialogLogic controls the flow of the challenge:
 * - current question index
 * - score
 * - progression
 */
public class DialogLogic {

    private final ChallengeService challengeService;
    private int currentIndex = 0;
    private int score = 0;

    public DialogLogic(ChallengeService challengeService) {
        this.challengeService = challengeService;
    }

    public String getWelcomeMessage() {
        return "Welcome to ChallengeBot! Answer the questions as best as you can.\n";
    }

    public boolean isFinished() {
        return currentIndex >= challengeService.getTotalQuestions();
    }

    public String getCurrentQuestionText() {
        Question q = challengeService.getQuestion(currentIndex);
        return q.getText();
    }

    public String processAnswer(String userAnswer) {
        boolean correct = challengeService.isCorrectAnswer(currentIndex, userAnswer);

        String feedback;
        if (correct) {
            score++;
            feedback = "Correct!";
        } else {
            String correctAnswer = challengeService.getQuestion(currentIndex).getAnswer();
            feedback = "Incorrect. The correct answer was: " + correctAnswer;
        }

        currentIndex++;
        return feedback;
    }

    public int getScore() {
        return score;
    }

    public int getTotalQuestions() {
        return challengeService.getTotalQuestions();
    }
}
// TODO: Add welcome message
// TODO: Add method to get current question text
// TODO: Add method to process user answer
// TODO: Add method to check if challenge is finished

