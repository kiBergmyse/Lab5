package commands;

import collection.Movie;
import handlers.CollectionHandler;
import java.util.HashMap;
import java.util.Map;

/** Команда для группировки элементов коллекции по операторам. */
public class GroupCountingByOperatorCommand implements Command {
    /** Ссылка на обработчик коллекции */
    private final CollectionHandler collectionHandler;

    /**
     * Конструктор команды.
     * @param collectionHandler Объект для доступа к коллекции.
     */
    public GroupCountingByOperatorCommand(CollectionHandler collectionHandler) {
        this.collectionHandler = collectionHandler;
    }

    /**
     * Выполняет группировку и подсчет элементов.
     * @param args Аргументы команды (не требуются).
     */
    @Override
    public void execute(String[] args) {
        var movies = collectionHandler.getCollection().values();

        if (movies.isEmpty()) {
            System.out.println("Коллекция пуста.");
            return;
        }
        Map<String, Integer> counts = countOperators(movies);
        printGroups(counts);
    }

    /**
     * Этот метод считает, сколько раз встречается каждый оператор.
     */
    private Map<String, Integer> countOperators(java.util.Collection<Movie> movies) {
        Map<String, Integer> counts = new HashMap<>();

        for (Movie movie : movies) {
            String key = (movie.getOperator() != null) ? movie.getOperator().getName() : "Оператор не указан";
            counts.put(key, counts.getOrDefault(key, 0) + 1);
        }
        return counts;
    }

    /**
     * Этот метод твыводит результат.
     */
    private void printGroups(Map<String, Integer> counts) {
        System.out.println("Группировка фильмов по операторам:");
        for (Map.Entry<String, Integer> entry : counts.entrySet()) {
            System.out.println("- " + entry.getKey() + ": " + entry.getValue() + " фильм(ов)");
        }
    }
    
    /** @return Имя команды. */
    @Override
    public String getName() {
        return "group_counting_by_operator"; 
    }

    /** @return Описание команды. */
    @Override
    public String getDescription() {
        return "сгруппировать элементы коллекции по значению поля operator, вывести количество элементов в каждой группе";
    }
}