package challenge.service;

import challenge.logic.DialogLogic;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UserSessionStoreTest {

    @Test
    void storeCreatesIndependentSessions() {
        ChallengeService service = new ChallengeService();
        UserSessionStore store = new UserSessionStore(service);

        DialogLogic user1 = store.getOrCreateSession(1L);
        DialogLogic user2 = store.getOrCreateSession(2L);

        assertNotSame(user1, user2, "Each user must have an independent session");
    }

    @Test
    void resetCreatesNewSession() {
        ChallengeService service = new ChallengeService();
        UserSessionStore store = new UserSessionStore(service);

        DialogLogic oldSession = store.getOrCreateSession(1L);
        store.resetSession(1L);
        DialogLogic newSession = store.getOrCreateSession(1L);

        assertNotSame(oldSession, newSession, "Reset must create a new session");
    }
}