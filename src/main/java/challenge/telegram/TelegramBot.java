package challenge.telegram;

import challenge.logic.DialogLogic;
import challenge.service.ChallengeService;
import challenge.service.UserSessionStore;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.TelegramBotsApi;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * Telegram adapter class.
 * Handles Telegram API only.
 * Does NOT contain dialog logic.
 */
public class TelegramBot extends TelegramLongPollingBot {

    private final String botToken;
    private final String botUsername;

    private final ChallengeService service = new ChallengeService();
    private final UserSessionStore sessionStore = new UserSessionStore(service);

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

        long chatId = update.getMessage().getChatId();
        String chatIdStr = String.valueOf(chatId);
        String text = update.getMessage().getText();

        // Get or create user session
        DialogLogic logic = sessionStore.getOrCreateSession(chatId);

        switch (text) {

            case "/start":
                sessionStore.resetSession(chatId);
                send(chatIdStr, "Я ChallengeBot. Напишите /challenge чтобы получить задание или /help.");
                break;

            case "/help":
                send(chatIdStr,
                        "/start — перезапустить бота\n" +
                                "/challenge — начать новый челлендж\n" +
                                "/next — перейти к следующему вопросу\n" +
                                "/reset — сбросить прогресс");
                break;

            case "/challenge":
                sessionStore.resetSession(chatId);
                send(chatIdStr, logic.getCurrentQuestionText());
                break;

            case "/next":
                if (logic.isFinished()) {
                    send(chatIdStr, "Вы уже прошли все вопросы. Напишите /challenge чтобы начать заново.");
                    break;
                }
                logic.nextQuestion();
                send(chatIdStr, logic.getCurrentQuestionText());
                break;

            case "/reset":
                sessionStore.resetSession(chatId);
                send(chatIdStr, "Прогресс сброшен. Напишите /challenge чтобы начать заново.");
                break;

            default:
                if (text.startsWith("/")) {
                    send(chatIdStr, "Неизвестная команда. Напишите /help.");
                    return;
                }

                if (logic.isFinished()) {
                    send(chatIdStr, "Вы уже завершили челлендж. Напишите /challenge чтобы начать заново.");
                    return;
                }

                String feedback = logic.processAnswer(text);
                send(chatIdStr, feedback);

                if (logic.isFinished()) {
                    send(chatIdStr, "Ваш результат: " + logic.getScore() + "/" + logic.getTotalQuestions());
                    return;
                }

                send(chatIdStr, logic.getCurrentQuestionText());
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