package ru.oop2025;

public class Summarizer {
    public int sum(int a, int b) {
        return a + b;
    }

    /**
     * Тест-клиент: для ознакомления, не используем для автотестов
     *
     * Для того, чтобы заработал assert, необходимо при запуске передавать VM-option -ea
     * */
    public static void main(String[] args) {
        Summarizer summarizer = new Summarizer();

        assert summarizer.sum(0, 0) == 0;
        assert summarizer.sum(-1, 1) == 0;
        assert summarizer.sum(2, 2) == 4;
    }
}
