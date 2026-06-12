package commands;

import java.util.Map;

/** Команда для вывода справочной информации. */

public class HelpCommand implements Command {
    /** Карта всех доступных команд в системе */
    private final Map<String, Command> commands;

    /**
     * Конструктор
     * @param commands Карта команд, хранящаяся в {@link handlers.Console}.
     */
    public HelpCommand(Map<String, Command> commands) {
        this.commands = commands;
    }

    /**
     * Выводит список всех доступных команд вместе с их описанием.
     * @param args Аргументы команды (не требуются).
     */
    @Override
    public void execute(String[] args) {
        System.out.println("Список доступных команд:");
        for (Command command : commands.values()) {
            System.out.printf("- %-25s : %s%n", command.getName(), command.getDescription());
        }
    }

    /** @return Имя команды. */
    @Override
    public String getName() {
        return "help";
    }
    
    /** @return Описание команды. */
    @Override
    public String getDescription() {
        return "вывести справку по доступным командам";
    }
}