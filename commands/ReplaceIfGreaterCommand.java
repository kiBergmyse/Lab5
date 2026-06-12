package commands;

import collection.Movie;
import handlers.CollectionHandler;
import handlers.MovieAsker;

/** Команда для замены элемента в коллекции по ключу. */
public class ReplaceIfGreaterCommand implements Command {
    /** Обработчик коллекции */
    private final CollectionHandler collectionHandler;
    /** Объект для интерактивного ввода данных нового фильма */
    private final MovieAsker movieAsker;

    /**
     * Конструктор
     * @param collectionHandler Объект для работы с коллекцией.
     * @param movieAsker Объект для создания нового элемента.
     */
    public ReplaceIfGreaterCommand(CollectionHandler collectionHandler, MovieAsker movieAsker) {
        this.collectionHandler = collectionHandler;
        this.movieAsker = movieAsker;
    }

    /**
     * Выполняет сравнение и возможную замену элемента
     * * @param args Аргументы команды
     */
    @Override
    public void execute(String[] args) {
        if (args.length < 1) {
            System.out.println("Введите команду с ключом");
            return;
        }

        try {
            Integer key = Integer.parseInt(args[0]);
            Movie oldMovie = collectionHandler.getCollection().get(key);

            if (oldMovie == null) {
                System.out.println("Элемента с таким ключом не существует.");
                return;
            }

            System.out.println("Введите данные нового фильма для сравнения:");
            Movie newMovie = createNewMovie(oldMovie.getId());
            replaceIfBetter(key, oldMovie, newMovie);
            if (newMovie.compareTo(oldMovie) > 0) {
                collectionHandler.getCollection().put(key, newMovie);
                System.out.println("Фильм заменен");
            } else {
                System.out.println("Замена не произведена");
            }

        } catch (NumberFormatException e) {
            System.out.println("Ключ должен быть числом.");
        }
    }

    /**
     * Метод для создания объекта. 
     */
    private Movie createNewMovie(long id) {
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

    /**
     * Метод для выполнения логики замены.
     */
    private void replaceIfBetter(Integer key, Movie oldMovie, Movie newMovie) {
        if (newMovie.compareTo(oldMovie) > 0) {
            collectionHandler.getCollection().put(key, newMovie);
            System.out.println("Новое значение больше старого, замена произведена.");
        } else {
            System.out.println("Новое значение меньше или равно старому, замена не произведена");
        }
}

    /** @return Имя команды с указанием параметров. */
    @Override
    public String getName() {
        return "replace_if_greater null {element}";
    }
    
    /** @return Описание команды. */
    @Override
    public String getDescription() {
        return "заменить значение по ключу, если новое значение больше старого";
    }
}