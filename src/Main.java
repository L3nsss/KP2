import events.EventManager;
import modules.AuthModule;
import modules.LogModule;
import modules.UserInterfaceModule;

public class Main {
    public static void main(String[] args) {

        EventManager manager = EventManager.getInstance();

        // підписники
        manager.subscribe(new LogModule());
        manager.subscribe(new UserInterfaceModule());

        // генератор подій
        AuthModule auth = new AuthModule();

        // демонстрація
        auth.login("admin", "1234");   // успіх
        auth.logout();

        System.out.println("-----");

        auth.login("user", "0000");    // помилка доступу
    }
}
