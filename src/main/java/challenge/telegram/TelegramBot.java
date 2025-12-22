package challenge.telegram;

import challenge.logic.DialogLogic;
import challenge.service.ChallengeService;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.TelegramBotsApi;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class TelegramBot extends TelegramLongPollingBot {

    private final String botToken;
    private final String botUsername;

    private final ChallengeService service = new ChallengeService();
    private final DialogLogic logic = new DialogLogic(service);

    public TelegramBot() {
        System.out.println("TelegramBot starting...");

        Properties props = new Properties();
        try {

            props.load(new FileInputStream("config.properties"));
            System.out.println("Config loaded");
        } catch (IOException e) {
            System.out.println("ERROR loading config: " + e.getMessage());
            throw new RuntimeException("Cannot load config.properties", e);
        }

        this.botToken = props.getProperty("bot.token");
        this.botUsername = props.getProperty("bot.username");

        System.out.println("Username = " + botUsername);

        try {
            //to register the bot
            TelegramBotsApi api = new TelegramBotsApi(DefaultBotSession.class);
            api.registerBot(this);
            System.out.println("Bot Started!");
        } catch (Exception e) {
            System.out.println("ERROR registering bot: " + e.getMessage());
            throw new RuntimeException("Failed to register bot", e);
        }


    }

    @Override
    public String getBotUsername() {
        return botUsername;
    }

    @Override
    public String getBotToken() {
        return botToken;
    }

    @Override
    public void onUpdateReceived(Update update) {
        System.out.println("Update received");

        if (!update.hasMessage() || !update.getMessage().hasText()) {
            System.out.println("No text message");
            return;
        }

        String chatId = update.getMessage().getChatId().toString();
        String text = update.getMessage().getText();

        switch (text) {

            case "/start":
                send(chatId, "Я ChallengeBot. Напишите /challenge чтобы получить задание или /help(помочь).");
                break;

            case "/help":
                send(chatId,
                        "/start — перезапустить бота\n" +
                                "/challenge — начать новый челлендж\n" +
                                "/next — перейти к следующему вопросу\n" +
                                "/reset — сбросить прогресс");
                break;

            case "/challenge":
                logic.reset();
                send(chatId, logic.getCurrentQuestionText());
                break;

            case "/next":
                if (logic.isFinished()) {
                    send(chatId, "Вы уже прошли все вопросы. Напишите /challenge чтобы начать заново.");
                    break;
                }
                logic.nextQuestion();
                send(chatId, logic.getCurrentQuestionText());
                break;

            case "/reset":
                logic.reset();
                send(chatId, "Прогресс сброшен. Напишите /challenge чтобы начать заново.");
                break;

            default:
                // Commande inconnue
                if (text.startsWith("/")) {
                    send(chatId, "Неизвестная команда. Напишите /help.");
                    return;
                }

                // Si le quiz est terminé → bloquer les réponses
                if (logic.isFinished()) {
                    send(chatId, "Вы уже завершили челлендж. Напишите /challenge чтобы начать заново.");
                    return;
                }

                // Réponse normale
                String feedback = logic.processAnswer(text);
                send(chatId, feedback);

                // Si terminé → afficher score
                if (logic.isFinished()) {
                    send(chatId, "Ваш результат: " + logic.getScore() + "/" + logic.getTotalQuestions());
                    return;
                }

                // SINON → envoyer automatiquement la question suivante
                send(chatId, logic.getCurrentQuestionText());
                break;
        }
    }
    private void send(String chatId, String text) {
        try {
            execute(new SendMessage(chatId, text));
        } catch (TelegramApiException e) {
            System.out.println("ERROR sending message: " + e.getMessage());
        }
    }
}