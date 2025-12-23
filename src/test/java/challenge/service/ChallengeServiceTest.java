package challenge.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ChallengeServiceTest {

    @Test
    void questionsAndAnswersHaveSameSize() {
        ChallengeService service = new ChallengeService();

        assertEquals(
                service.getQuestions().size(),
                service.getAnswers().size(),
                "Questions and answers must have the same size"
        );
    }

    @Test
    void questionsAreNotEmpty() {
        ChallengeService service = new ChallengeService();

        assertFalse(service.getQuestions().isEmpty(), "Questions list must not be empty");
    }
}