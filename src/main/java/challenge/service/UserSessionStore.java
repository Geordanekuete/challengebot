package challenge.service;

import challenge.logic.DialogLogic;

import java.util.HashMap;
import java.util.Map;

/**
 * Stores dialog sessions for multiple users.
 */
public class UserSessionStore {

    private final Map<Long, DialogLogic> sessions = new HashMap<>();
    private final ChallengeService service;

    public UserSessionStore(ChallengeService service) {
        this.service = service;
    }

    public DialogLogic getOrCreateSession(long chatId) {
        return sessions.computeIfAbsent(chatId, id -> new DialogLogic(service));
    }

    public void resetSession(long chatId) {
        sessions.put(chatId, new DialogLogic(service));
    }
}