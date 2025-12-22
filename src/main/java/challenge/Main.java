package challenge;

import challenge.telegram.TelegramBot;

public class Main {
    public static void main(String[] args) {
        System.out.println("Main started");
        new TelegramBot();
        System.out.println("The Bot started...");
    }
}