package handlers;

import commands.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Обрабатывает ввод пользователя
*/

public class Console {
    /** Карта, хранящая доступные команды */
    private final Map<String, Command> commands = new HashMap<>();
    /** Список для хранения истории последних введенных команд */
    private final List<String> history = new ArrayList<>();

    /**
     * Конструктор
     * * @param collectionHandler Объект для работы с коллекцией фильмов.
     * @param movieAsker Объект для интерактивного опроса данных о фильмах.
     */

    public Console(CollectionHandler collectionHandler, MovieAsker movieAsker) {
        commands.put("help", new HelpCommand(commands));
        commands.put("exit", new ExitCommand());
        commands.put("show", new ShowCommand(collectionHandler));
        commands.put("save", new SaveCommand(collectionHandler));
        commands.put("insert", new InsertCommand(collectionHandler, movieAsker));
        commands.put("info", new InfoCommand(collectionHandler));
        commands.put("update", new UpdateCommand(collectionHandler, movieAsker));
        commands.put("execute_script", new ExecuteCommand(this, movieAsker));
        commands.put("clear", new ClearCommand(collectionHandler));
        commands.put("history", new HistoryCommand(this));
        commands.put("remove_key", new RemoveKeyCommand(collectionHandler));
        commands.put("replace_if_greater", new ReplaceIfGreaterCommand(collectionHandler, movieAsker));
        commands.put("replace_if_lowe", new ReplaceIfLoweCommand(collectionHandler, movieAsker));
        commands.put("average_of_budget", new AverageOfBudgetCommand(collectionHandler));
        commands.put("filter_by_oscars_count", new FilterByOscarsCountCommand(collectionHandler));
    }
    
    /**
     * Метод для обработки строки, введенной пользователем.
     * Разбивает строку на имя команды и аргументы, добавляет команду в историю и запускает её выполнение.
     * * @param line строка ввода из консоли или файла.
     */
    public void handle(String line) {
        if (line.trim().isEmpty()) return;
        String[] tokens = line.trim().split("\\s+");
        String commandName = tokens[0].toLowerCase();
        
        Command command = commands.get(commandName);
        if (command != null) {
            history.add(commandName);
            if (history.size() > 10) {
                history.remove(0);
            }

            String[] args = java.util.Arrays.copyOfRange(tokens, 1, tokens.length);
            command.execute(args);
        } else {
            System.out.println("Неизвестная команда. Введите 'help'.");
        }
    }

    /**
     * Возвращает список последних выполненных команд.
     * * @return Список строк с названиями команд.
     */
    public List<String> getHistory() {
        return history;
    }
}