package commands;

import collection.Movie;
import handlers.CollectionHandler;
import handlers.MovieAsker;

/** Команда для замены элемента в коллекции */
public class ReplaceIfLoweCommand implements Command {
    private final CollectionHandler collectionHandler;
    private final MovieAsker movieAsker;

    /**
     * Конструктор
     * @param collectionHandler Объект для работы с коллекцией.
     * @param movieAsker Объект для создания нового элемента.
     */
    public ReplaceIfLoweCommand(CollectionHandler collectionHandler, MovieAsker movieAsker) {
        this.collectionHandler = collectionHandler;
        this.movieAsker = movieAsker;
    }

    /**
     * Выполняет сравнение и возможную замену элемента.
     * @param args Аргументы команды. Ожидается args[0] как Integer ключ.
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
                System.out.println("Элемента с таким ключом не существует в коллекции.");
                return;
            }
        
            System.out.println("Введите данные нового фильма для сравнения:");
            Movie newMovie = createNewMovie(oldMovie.getId());
            compareAndReplace(key, oldMovie, newMovie);

        } catch (NumberFormatException e) {
            System.out.println("Ключ должен быть целым числом.");
        }
    }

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

    private void compareAndReplace(Integer key, Movie oldMovie, Movie newMovie) {
        if (newMovie.compareTo(oldMovie) < 0) {
            collectionHandler.getCollection().put(key, newMovie);
            System.out.println("Новое значение меньше старого, замена произведена.");
        } else {
            System.out.println("Замена не произведена");
        }
    }

    /** @return Имя команды. */
    @Override
    public String getName() {
        return "replace_if_lowe";
    }

    /** @return Описание команды. */
    @Override
    public String getDescription() {
        return "заменить значение по ключу, если новое значение меньше старого";
    }
}