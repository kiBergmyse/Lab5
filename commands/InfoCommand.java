package commands;

import handlers.CollectionHandler;

/** Команда для вывода информации о коллекции. */
public class InfoCommand implements Command {
    /** Ссылка на обработчик коллекции */
    private final CollectionHandler collectionHandler;

    /**
     * Конструктор
     * @param handler Объект {@link CollectionHandler}, хранящий данные
     */
    public InfoCommand(CollectionHandler handler) {
        this.collectionHandler = handler;
    }

    /**
     * Выводит статистику по коллекции
     * @param args Аргументы команды (не требуются).
     */
    @Override
    public void execute(String[] args) {
        System.out.println(" Тип: " + collectionHandler.getCollection().getClass().getName());
        System.out.println(" Дата инициализации: " + collectionHandler.getLastInitTime());
        System.out.println(" Количество элементов: " + collectionHandler.getCollection().size());
    }

    /** @return Имя команды. */
    @Override
    public String getName() {
        return "info";
    }
    
    /** @return Описание команды. */
    @Override
    public String getDescription() {
        return "вывести информацию о коллекции";
    }
}