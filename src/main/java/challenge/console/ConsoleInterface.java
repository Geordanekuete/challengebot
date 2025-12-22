package challenge.console;

import challenge.logic.DialogLogic;
import challenge.service.ChallengeService;

import java.util.Scanner;

/**
 * ConsoleInterface handles user input/output
 * and contains the main() entry point.
 */
public class ConsoleInterface {

    public static void main(String[] args) {
        ChallengeService service = new ChallengeService();
        DialogLogic logic = new DialogLogic(service);
        Scanner scanner = new Scanner(System.in);

        System.out.println(logic.getWelcomeMessage());

        while (!logic.isFinished()) {
            System.out.println("Question " + (logic.getTotalQuestions() - (logic.getTotalQuestions() - 1)) + ":");
            System.out.println(logic.getCurrentQuestionText());
            System.out.print("Your answer: ");

            String userAnswer = scanner.nextLine();
            String feedback = logic.processAnswer(userAnswer);

            System.out.println(feedback + "\n");
        }

        System.out.println("Challenge finished!");
        System.out.println("Your score: " + logic.getScore() + "/" + logic.getTotalQuestions());
    }
}

        // TODO: Add console loop (done)
        // TODO: Print welcome message
        // TODO: Ask questions and read user input
        // TODO: Print feedback