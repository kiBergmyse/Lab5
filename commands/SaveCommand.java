package commands;

import handlers.CollectionHandler;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;

/** Команда для сохранения колекции в файл */
public class SaveCommand implements Command {
    private final CollectionHandler collectionHandler;

    public SaveCommand(CollectionHandler handler) {
        this.collectionHandler = handler;
    }

    /**
     * Записывает коллекцию в файл
     * * @param args пустой аргумент
     */
    @Override
    public void execute(String[] args) {
        String path = collectionHandler.getFilePath();
        try (FileOutputStream output = new FileOutputStream(path); OutputStreamWriter writer = new OutputStreamWriter(output, StandardCharsets.UTF_8)) {
            collectionHandler.getGson().toJson(collectionHandler.getCollection(), writer);
            System.out.println("Коллекция успешно сохранена в: " + path);
        } catch (IOException e) {
            System.out.println("Ошибка при сохранении");
        }
    }

    @Override public String getName() {
        return "save";
    }

    @Override public String getDescription() {
        return "сохранить коллекцию в файл";
    }
}