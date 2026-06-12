package handlers;

import collection.Movie;
import com.google.gson.*;
import com.google.gson.reflect.TypeToken;

import java.io.*;
import java.lang.reflect.Type;
import java.time.LocalDateTime;
import java.util.TreeMap;


/**
 * Обеспечивает загрузку из файла, валидацию элементов и хранение коллекции.
 */
public class CollectionHandler {
    /** Основная коллекция для хранения объектов Movie с целочисленным ключом */
    private TreeMap<Integer, Movie> treeMap = new TreeMap<>();
    /** Время запуска приложения */
    private final LocalDateTime lastInitTime;

    /** * Объект Gson с настроенными адаптерами для работы с датами 
     */
    // адаптор для Gson (он не умеет читать библиотеки LocalDateTime по умолчанию)
    private final com.google.gson.Gson gson = new com.google.gson.GsonBuilder()
    .setPrettyPrinting()
    .registerTypeAdapter(java.time.LocalDateTime.class, (com.google.gson.JsonSerializer<java.time.LocalDateTime>) (src, type, context) -> new com.google.gson.JsonPrimitive(src.toString()))
    .registerTypeAdapter(java.time.LocalDateTime.class, (com.google.gson.JsonDeserializer<java.time.LocalDateTime>) (json, type, context) -> java.time.LocalDateTime.parse(json.getAsString()))
    .registerTypeAdapter(java.time.LocalDate.class, (com.google.gson.JsonSerializer<java.time.LocalDate>) (src, type, context) -> new com.google.gson.JsonPrimitive(src.toString()))
    .registerTypeAdapter(java.time.LocalDate.class, (com.google.gson.JsonDeserializer<java.time.LocalDate>) (json, type, context) -> java.time.LocalDate.parse(json.getAsString()))
    .create();

    /**
     * Конструктор
     */
    public CollectionHandler() {
        this.treeMap = new TreeMap<>();
        this.lastInitTime = LocalDateTime.now();
    }

    /**
     * Загружает коллекцию из файла, если файл отсутствует или пуст, выводит соответствующее уведомление. После загрузки данные проходят обязательную валидацию.
     */
    public void load() {
        File file = new File(getFilePath());
        if (!file.exists() || file.length() == 0) {
            System.out.println("Файл базы данных не найден или пуст.");
            return;
        }

        try (Reader reader = new FileReader(file)) {
            Type type = new TypeToken<TreeMap<Integer, Movie>>(){}.getType();
            TreeMap<Integer, Movie> rawData = gson.fromJson(reader, type);
            
            if (rawData != null) {
                this.treeMap = validateCollection(rawData);
                System.out.println("Коллекция успешно загружена! Элементов: " + treeMap.size());
            }
        } catch (Exception e) {
            System.out.println("Ошибка при загрузке: " + e.getMessage());
        }
    }

    /**
     * Метод, который отвечает за проверку данных
     */
    private TreeMap<Integer, Movie> validateCollection(TreeMap<Integer, Movie> rawData) {
        TreeMap<Integer, Movie> validMap = new TreeMap<>();
        
        for (var entry : rawData.entrySet()) {
            Movie movie = entry.getValue();
            if (movie != null && movie.isValid()) {
                validMap.put(entry.getKey(), movie);
            } else {
                System.out.println("Предупреждение: Элемент с ID " + 
                    (movie != null ? movie.getId() : "unknown") + " не прошел валидацию.");
            }
        }
        return validMap;
    }

    /** @return Объект настроенного парсера Gson. */
    public Gson getGson() {
        return gson;
    }

    /** @return Имя файла или путь к файлу */
    public String getFilePath() {
        return "data.json";
    }

    /** @return Текущая рабочая коллекция. */
    public TreeMap<Integer, Movie> getCollection() {
        return treeMap;
    }

    public LocalDateTime getLastInitTime() {
        return lastInitTime;
    }

    /**
     * Ищет ключ в коллекции по уникальному идентификатору объекта Movie.
     * * @param id Уникальный номер фильма (Movie ID).
     * @return Ключ в TreeMap, если объект найден, null если не найден .
     */
    public Integer getKeyById(long id) {
        for (java.util.Map.Entry<Integer, Movie> entry : treeMap.entrySet()) {
            if (entry.getValue().getId() == id) return entry.getKey();
        }
        return null;
    }
}