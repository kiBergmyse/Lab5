package commands;

import collection.*;
import handlers.CollectionHandler;
import handlers.MovieAsker;

/** Команда для добавления нового элемента в коллекцию. */
public class InsertCommand implements Command {
    /** Обработчик для записи данных в коллекцию */
    private final CollectionHandler collectionHandler;
    /** Объект для опроса пользователя и валидации полей */
    private final MovieAsker movieAsker;

    /**
     * Конструктор
     * @param handler Объект для работы с коллекцией.
     * @param asker Объект для ввода.
     */
    public InsertCommand(CollectionHandler handler, MovieAsker asker) {
        this.collectionHandler = handler;
        this.movieAsker = asker;
    }

    /**
     * Добавление нового фильма.
     * * @param args Аргументы команды
     */
    @Override
    public void execute(String[] args) {
        if (args.length < 1) {
            System.out.println("Введите insert вместе с аргументом");
            return;
        }

        try {
            Integer key = Integer.parseInt(args[0]);
            if (collectionHandler.getCollection().containsKey(key)) {
                System.out.println("Элемент с таким ключом уже существует");
                return;
            }

            Movie movie = createNewMovie(key);
            collectionHandler.getCollection().put(key, movie);
            System.out.println("Элемент успешно добавлен!");

            
        } catch (NumberFormatException e) {
            System.out.println("Ключ должен быть целым числом, введите другой ключ");
        } catch (Exception e) {
            System.out.println("Произошла ошибка при добавлении: " + e.getMessage());
        }
    }

    /**
     * Отдельный метод, который отвечает за создание экземпляра Movie
     */
    private Movie createNewMovie(Integer key) {
        return new Movie(
            key.longValue(),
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
        return "insert";
    }

    /** @return Описание команды. */
    @Override
    public String getDescription() { 
        return "добавить новый элемент с заданным ключом"; 
    }
}