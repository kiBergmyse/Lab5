package commands;

import handlers.Console;
import handlers.MovieAsker;
import java.io.*;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

/**
 * Команда для исполнения скрипта из файла.
 */
public class ExecuteCommand implements Command {
    /** Ссылка на объект управления командами */
    private final Console console;
    /** Объект для переключения источника данных при вводе полей объекта */
    private final MovieAsker movieAsker;
    /** Статическое множество для отслеживания запущенных скриптов в текущем стеке вызовов */
    private static final Set<String> scriptStack = new HashSet<>();

    /**
     * Конструктор
     * @param console Объект {@link Console} для обработки команд из файла.
     * @param movieAsker Объект {@link MovieAsker} для смены источника данных при чтении полей.
     */
    public ExecuteCommand(Console console, MovieAsker movieAsker) {
        this.console = console;
        this.movieAsker = movieAsker;
    }

    /**
     * Выполняет чтение и последовательный запуск команд из файла.
     * @param args Массив аргументов. args[0] — путь к файлу скрипта.
     */
    @Override
    public void execute(String[] args) {
        if (args.length < 1) {
            System.out.println("Введите имя файла вместе с командой");
            return;
        }
        File file = new File(args[0]);
        if (!checkFileAndRecursion(file)) return;
        runScriptProcess(file);
    }

    /**
     * Проверка на существование файла и предотвращение рекурсии
     */
    private boolean checkFileAndRecursion(File file) {
        if (!file.exists()) {
            System.out.println("Файл не найден по пути: " + file.getAbsolutePath());
            return false;
        }
        if (scriptStack.contains(file.getAbsolutePath())) {
            System.out.println("Обнаружена рекурсия в скрипте, скрипт не запущен: " + file.getName());
            return false;
        }
        return true;
    }

    /**
     * открытие файла и управление MovieAsker
     */
    private void runScriptProcess(File file) {
        scriptStack.add(file.getAbsolutePath());

        try (Scanner fileScanner = new Scanner(file)) {
            // Меняем сканер на файловый
            movieAsker.setScanner(fileScanner);
            readCommands(fileScanner);
            
        } catch (FileNotFoundException e) {
            System.out.println("Файл не найден.");
        } finally {
            // Возвращаем стандартный ввод и чистим стек
            movieAsker.setScanner(new Scanner(System.in));
            scriptStack.remove(file.getAbsolutePath());
        }
    }

    /**
     * Чтение строк из файла и отправка их в консоль
     */
    private void readCommands(Scanner fileScanner) {
        while (fileScanner.hasNextLine()) {
            String line = fileScanner.nextLine().trim();
            if (line.isEmpty() || line.startsWith("#")) continue;

            console.handle(line);
        }
    }

    /** @return Имя команды с указанием ожидаемого параметра. */
    @Override
    public String getName() {
        return "execute_script file_name";
    }
    
    /** @return Подробное описание принципа работы скрипта. */
    @Override  
    public String getDescription() {
        return "считать и исполнить скрипт из указанного файла. В скрипте содержатся команды в таком же виде, в котором их вводит пользователь в интерактивном режиме.";
    }
}