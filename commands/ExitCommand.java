package commands;

/** Команда для завершения работы приложения */
public class ExitCommand implements Command {
    /**
     * Прерывает выполнение программы.
     * @param args Аргументы команды (не требуются).
     */
    @Override
    public void execute(String[] args) {
        System.exit(0);
    }

    /** @return Имя команды. */
    @Override
    public String getName() {
        return "exit";
    }

    /** @return Описание команды. */
    @Override
    public String getDescription() {
        return "завершить программу (без сохранения в файл)";
    }
}