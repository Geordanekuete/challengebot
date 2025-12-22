package challenge.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for ChallengeService.
 */
public class ChallengeServiceTest {

    @Test
    void testTotalQuestions() {
        ChallengeService service = new ChallengeService();
        assertEquals(3, service.getTotalQuestions(), "There should be 3 questions loaded");
    }

    @Test
    void testGetQuestion() {
        ChallengeService service = new ChallengeService();
        Question q = service.getQuestion(0);

        assertNotNull(q);
        assertEquals("What is 2 + 2?", q.getText());
    }

    @Test
    void testCorrectAnswer() {
        ChallengeService service = new ChallengeService();
        assertTrue(service.isCorrectAnswer(0, "4"));
    }

    @Test
    void testIncorrectAnswer() {
        ChallengeService service = new ChallengeService();
        assertFalse(service.isCorrectAnswer(0, "5"));
    }
}