package commands;

import handlers.CollectionHandler;

/** Команда для вывода всех элементов коллекции */
public class ShowCommand implements Command {
    /** Ссылка на обработчик коллекции */
    private final CollectionHandler collectionHandler;

    /**
     * Конструктор
     * @param handler Объект {@link CollectionHandler}, содержащий коллекцию
     */
    public ShowCommand(CollectionHandler handler) {
        this.collectionHandler = handler;
    }

    /**
     * Выводит все пэлементы из коллекции.
     * @param args Аргументы команды (не требуются).
     */
    @Override
    public void execute(String[] args) {
        var map = collectionHandler.getCollection();
        if (map.isEmpty()) {
            System.out.println("Коллекция пуста.");
            return;
        }
        
        for (var entry : map.entrySet()) {
            System.out.println("Ключ: " + entry.getKey() + " | " + entry.getValue());
        }
    }

    /** @return Имя команды. */
    @Override
    public String getName() {
        return "show";
    }

    /** @return Описание команды. */
    @Override
    public String getDescription() {
        return "вывести все элементы коллекции"; 
    }
}