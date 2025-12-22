package challenge.console;

import challenge.logic.DialogLogic;
import challenge.service.ChallengeService;

/**
 * ConsoleInterface handles user input/output
 * and contains the main() entry point.
 */
public class ConsoleInterface {

    public static void main(String[] args) {
        ChallengeService service = new ChallengeService();
        DialogLogic logic = new DialogLogic(service);

        // TODO: Add console loop
        // TODO: Print welcome message
        // TODO: Ask questions and read user input
        // TODO: Print feedback
    }
}