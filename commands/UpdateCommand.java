package commands;

import collection.Movie;
import handlers.CollectionHandler;
import handlers.MovieAsker;

/** Команда для обновления существующего элемента коллекции по его ID. */
public class UpdateCommand implements Command {
    /** Обработчик коллекции для поиска и замены данных */
    private final CollectionHandler collectionHandler;
    /** Объект для ввода новых полей фильма */
    private final MovieAsker movieAsker;

    /**
     * Конструктор
     * @param collectionHandler Объект для работы с данными коллекции.
     * @param movieAsker Объект для создания нового элемента.
     */
    public UpdateCommand(CollectionHandler collectionHandler, MovieAsker movieAsker) {
        this.collectionHandler = collectionHandler;
        this.movieAsker = movieAsker;
    }
    
    /**
     * Выполняет поиск объекта по ID и его обновление.
     * * @param args Аргументы команды. Ожидается args[0] как Long ID.
     */
    @Override
    public void execute(String[] args) {
        if (args.length < 1) {
            System.out.println("Введите команду вмсте с ID");
            return;
        }

        try {
            long id = Long.parseLong(args[0]); 
            Integer key = collectionHandler.getKeyById(id);

            if (key == null) {
                System.out.println("Фильм с таким ID не найден.");
                return;
            }
            System.out.println("Введитк новые данные");
            Movie updatedMovie = createUpdatedMovie(id);
            collectionHandler.getCollection().put(key, updatedMovie);
        } catch (NumberFormatException e) {
            System.out.println("ID должен быть числом.");
        }
    }

    /**
     * метод, для создания объекта.
     */
    private Movie createUpdatedMovie(long id) {
        return new Movie(
            id,
            movieAsker.askMovieName(),
            movieAsker.askCoordinates(),
            java.time.LocalDateTime.now(), 
            movieAsker.askOscarsCount(),
            movieAsker.askBudget(),
            movieAsker.askTagline(),
            movieAsker.askGenre(),
            movieAsker.askOperator()
        );
    }

    /** @return Имя команды. */
    @Override
    public String getName() {
        return "update";
    }

    /** @return Описание команды. */
    @Override
    public String getDescription() {
        return "обновить значение элемента по ID";
    }
}