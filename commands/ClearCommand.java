package commands;

import handlers.CollectionHandler;

/** Команда для полной очистки коллекции */
public class ClearCommand implements Command {
    /** Обработчик коллекции для доступа к данным */
    private final CollectionHandler collectionHandler;

    /**
     * Конструктор команды.
     * @param collectionHandler Объект для управления коллекцией.
     */
    public ClearCommand(CollectionHandler collectionHandler) {
        this.collectionHandler = collectionHandler;
    }

    /**
     * Выполняет очистку коллекции
     * @param args Аргументы команды (не требуются).
     */
    @Override
    public void execute(String[] args) {
        if (collectionHandler.getCollection().isEmpty()) {
            return;
        }
        
        collectionHandler.getCollection().clear();
    }

    /** @return Имя команды. */
    @Override
    public String getName() { 
        return "clear";
    }
    
    /** @return Описание команды. */
    @Override
    public String getDescription() {
        return "очистить коллекцию";
    }
}