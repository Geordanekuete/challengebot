package challenge.logic;

import challenge.service.ChallengeService;

public class DialogLogic {

    private final ChallengeService service;

    private int currentIndex = 0;
    private int score = 0;

    public DialogLogic(ChallengeService service) {
        this.service = service;
    }

    // --- Reset le quiz ---
    public void reset() {
        currentIndex = 0;
        score = 0;
    }

    // --- Passe à la question suivante ---
    public void nextQuestion() {
        if (currentIndex < service.getTotalQuestions() - 1) {
            currentIndex++;
        } else {
            currentIndex = service.getTotalQuestions(); // marque comme terminé
        }
    }

    // --- Retourne le texte de la question actuelle ---
    public String getCurrentQuestionText() {
        return service.getQuestion(currentIndex).getQuestion();
    }

    // --- Traite la réponse ---
    public String processAnswer(String userAnswer) {
        boolean correct = service.getQuestion(currentIndex).isCorrect(userAnswer);

        if (correct) {
            score++;
        }

        String feedback = correct ? "Correct!" :
                "Incorrect. The correct answer was: " + service.getQuestion(currentIndex).getAnswer();

        // Passe à la question suivante ou marque la fin
        if (currentIndex < service.getTotalQuestions() - 1) {
            currentIndex++;
        } else {
            // On marque explicitement la fin du quiz
            currentIndex = service.getTotalQuestions();
        }

        return feedback;
    }

    // --- Vérifie si le quiz est terminé ---
    public boolean isFinished() {
        return currentIndex >= service.getTotalQuestions();
    }

    public int getScore() {
        return score;
    }

    public int getTotalQuestions() {
        return service.getTotalQuestions();
    }
}