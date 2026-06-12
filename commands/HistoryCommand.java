package commands;

import handlers.Console;
import java.util.List;

/** Команда для вывода истории последних выполненных команд. */
public class HistoryCommand implements Command {
    /** Ссылка на консоль, в которой хранится список истории */
    private final Console console;
    /**
     * Конструктор 
     * @param console Объект {@link Console}, предоставляющий доступ к списку истории.
     */
    public HistoryCommand(Console console) {
        this.console = console;
    }

    /**
     * Выводит список последних выполненных команд.
     * @param args Аргументы команды (не требуются).
     */
    @Override
    public void execute(String[] args) {
        List<String> history = console.getHistory();
        
        if (history.isEmpty()) {
            System.out.println("История пока пуста.");
            return;
        }

        System.out.println("Последние команды:");
        for (int i = 0; i < history.size(); i++) {
            // Выводим в формате "1. command"
            System.out.println((i + 1) + "  " + history.get(i));
        }
    }

    /** @return Имя команды. */
    @Override
    public String getName() {
        return "history";
    }

    /** @return Описание команды */
    @Override
    public String getDescription() {
        return "вывести последние 10 команд (без их аргументов)";
    }
}