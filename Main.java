import handlers.CollectionHandler;
import handlers.Console;
import handlers.MovieAsker;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Программа запущена. Введите help для помощи");
        Scanner scanner = new Scanner(System.in);
        CollectionHandler collectionHandler = new CollectionHandler();
        MovieAsker asker = new MovieAsker(scanner);
        Console console = new Console(collectionHandler, asker); 

        collectionHandler.load();
        while (true) {
            System.out.print("% ");
            if (!scanner.hasNextLine()) break;
            console.handle(scanner.nextLine());
        }
    }
}
//.          execute_script text.txt