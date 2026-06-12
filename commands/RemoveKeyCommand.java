package commands;

import handlers.CollectionHandler;

/** Команда для удаления элемента из коллекции по его ключу. */
public class RemoveKeyCommand implements Command {
    /** Ссылка на обработчик коллекции */
    private final CollectionHandler collectionHandler;

    /**
     * Конструктор команды.
     * @param collectionHandler Объект для управления данными коллекции.
     */
    public RemoveKeyCommand(CollectionHandler collectionHandler) {
        this.collectionHandler = collectionHandler;
    }

    /**
     * Выполняет удаление элемента
     * @param args Аргументы команды
     */
    @Override
    public void execute(String[] args) {
        if (args.length < 1) {
            System.out.println("Неправильный аргумент");
            return;
        }

        try {
            Integer key = Integer.parseInt(args[0]);

            if (collectionHandler.getCollection().containsKey(key)) {
                collectionHandler.getCollection().remove(key);
                System.out.println("Фильм с ID " + key + " успешно удален");
            } else {
                System.out.println("Элемента с таким ключом в коллекции нет");
            }

        } catch (NumberFormatException e) {
            System.out.println("Ключ должен быть целым числом");
        }
    }

    /** @return Имя команды с указанием параметра. */
    @Override
    public String getName() {
        return "remove_key null";
    }

    /** @return Описание команды. */
    @Override
    public String getDescription() {
        return "удалить элемент из коллекции по его ключу";
    }
}