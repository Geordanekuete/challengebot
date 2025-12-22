package challenge.logic;

import challenge.service.ChallengeService;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for DialogLogic.
 */
public class DialogLogicTest {

    @Test
    void testInitialState() {
        DialogLogic logic = new DialogLogic(new ChallengeService());

        assertFalse(logic.isFinished());
        assertEquals(0, logic.getScore());
    }

    @Test
    void testProcessCorrectAnswer() {
        DialogLogic logic = new DialogLogic(new ChallengeService());

        String feedback = logic.processAnswer("4");

        assertEquals("Correct!", feedback);
        assertEquals(1, logic.getScore());
    }

    @Test
    void testProcessIncorrectAnswer() {
        DialogLogic logic = new DialogLogic(new ChallengeService());

        String feedback = logic.processAnswer("wrong");

        assertTrue(feedback.startsWith("Incorrect"));
        assertEquals(0, logic.getScore());
    }

    @Test
    void testFinishAfterAllQuestions() {
        DialogLogic logic = new DialogLogic(new ChallengeService());

        logic.processAnswer("4");
        logic.processAnswer("Paris");
        logic.processAnswer("extends");

        assertTrue(logic.isFinished());
    }
}