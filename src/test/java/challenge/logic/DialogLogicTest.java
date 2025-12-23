package challenge.logic;

import challenge.service.ChallengeService;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DialogLogicTest {

    @Test
    void correctAnswerIncreasesScore() {
        ChallengeService service = new ChallengeService();
        DialogLogic logic = new DialogLogic(service);

        String correct = service.getAnswers().get(0);

        logic.processAnswer(correct);

        assertEquals(1, logic.getScore(), "Score should increase after correct answer");
    }

    @Test
    void wrongAnswerDoesNotIncreaseScore() {
        ChallengeService service = new ChallengeService();
        DialogLogic logic = new DialogLogic(service);

        logic.processAnswer("WRONG");

        assertEquals(0, logic.getScore(), "Score must not increase after wrong answer");
    }

    @Test
    void nextQuestionAdvancesIndex() {
        ChallengeService service = new ChallengeService();
        DialogLogic logic = new DialogLogic(service);

        String q1 = logic.getCurrentQuestionText();
        logic.nextQuestion();
        String q2 = logic.getCurrentQuestionText();

        assertNotEquals(q1, q2, "Next question must be different");
    }

    @Test
    void logicFinishesAfterLastQuestion() {
        ChallengeService service = new ChallengeService();
        DialogLogic logic = new DialogLogic(service);

        int total = logic.getTotalQuestions();

        for (int i = 0; i < total; i++) {
            logic.processAnswer(service.getAnswers().get(i));
        }

        assertTrue(logic.isFinished(), "Logic must be finished after last question");
    }

    @Test
    void resetRestoresInitialState() {
        ChallengeService service = new ChallengeService();
        DialogLogic logic = new DialogLogic(service);

        logic.processAnswer(service.getAnswers().get(0));
        logic.nextQuestion();

        logic.reset();

        assertEquals(0, logic.getScore());
        assertFalse(logic.isFinished());
    }
}