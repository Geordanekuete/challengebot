package challenge.console;

import challenge.logic.DialogLogic;
import challenge.service.ChallengeService;

import java.util.Scanner;

public class ConsoleInterface {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DialogLogic logic = new DialogLogic(new ChallengeService());

        System.out.println("Welcome to ChallengeBot! Answer the questions as best as you can.");

        while (!logic.isFinished()) {
            System.out.println("\nQuestion:");
            System.out.println(logic.getCurrentQuestionText());

            System.out.print("Your answer: ");
            String answer = scanner.nextLine();

            System.out.println(logic.processAnswer(answer));
        }

        System.out.println("\nChallenge finished!");
        System.out.println("Your score: " + logic.getScore() + "/" + logic.getTotalQuestions());
    }
}

        // TODO: Add console loop (done)
        // TODO: Print welcome message (done)
        // TODO: Ask questions and read user input(done)
        // TODO: Print feedback(done)