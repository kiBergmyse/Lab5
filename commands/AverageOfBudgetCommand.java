package commands;

import collection.Movie;
import handlers.CollectionHandler;

/** Команда для вычисления среднего бюджета всех фильмов в коллекции.*/
public class AverageOfBudgetCommand implements Command {
    /** Обработчик коллекции для доступа к данным */
    private final CollectionHandler collectionHandler;

    /**
     * Конструктор
     * @param collectionHandler Объект для работы с коллекцией.
     */

    public AverageOfBudgetCommand(CollectionHandler collectionHandler) {
        this.collectionHandler = collectionHandler;
    }

    /**
     * Расчет среднего бюджета
     * * @param args Аргументы команды (не требуются).
     */
    @Override
    public void execute(String[] args) {
        var collection = collectionHandler.getCollection().values();

        if (collection.isEmpty()) {
            System.out.println("Коллекция пуста, средний бюджет: 0");
            return;
        }

        double totalBudget = 0;
        for (Movie movie : collection) {
            totalBudget += movie.getBudget();
        }

        double average = totalBudget / collection.size();
        
        // Округлим до 2 знаков для красоты
        System.out.printf("Средний бюджет всех фильмов в коллекции: %.2f%n", average);
    }

    /** @return Имя команды. */
    @Override
    public String getName() {
        return "average_of_budget";
    }

    /** @return Описание команды. */
    @Override
    public String getDescription() {
        return "вывести среднее значение поля budget для всех элементов коллекции";
    }
}