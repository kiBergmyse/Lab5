package commands;

import collection.Movie;
import handlers.CollectionHandler;

/** Команда для фильтрации элементов коллекции по количеству оскаров. */
public class FilterByOscarsCountCommand implements Command {
    /** Ссылка на обработчик коллекции */
    private final CollectionHandler collectionHandler;

    /**
     * Конструктор
     * @param collectionHandler Объект для доступа к коллекции.
     */
    public FilterByOscarsCountCommand(CollectionHandler collectionHandler) {
        this.collectionHandler = collectionHandler;
    }

    /**
     * Выполняет фильтрацию и вывод подходящих элементов.
     * @param args Аргументы команды.
     */
    @Override
    public void execute(String[] args) {
        if (args.length < 1) {
            System.out.println("Ошибка: Введите количество оскаров.");
            return;
        }
        try {
            long targetOscars = Long.parseLong(args[0]);
            filterAndPrint(targetOscars);

        } catch (NumberFormatException e) {
            System.out.println("Ошибка: Аргумент должен быть целым числом.");
        }
    }

    /**
     * Отдельный метод для поиска фильмов и вывода результата.
     * Отвечает только за перебор коллекции и печать.
     */
    private void filterAndPrint(long targetOscars) {
        var movies = collectionHandler.getCollection().values();
        boolean found = false;

        System.out.println("Результаты фильтрации (оскаров: " + targetOscars + "):");

        for (Movie movie : movies) {
            if (movie.getOscarsCount() == targetOscars) {
                System.out.println(movie);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Фильмов с таким количеством оскаров не найдено.");
        }
    }

    /** @return Имя команды. */
    @Override
    public String getName() {
        return "filter_by_oscars_count";
    }
    
    /** @return Описание команды. */
    @Override
    public String getDescription() {
        return "вывести элементы, значение поля oscarsCount которых равно заданному";
    }
}