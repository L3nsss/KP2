package modules;

import events.EventManager;

public class AuthModule {

    public void login(String username, String password) {
        if ("admin".equals(username) && "1234".equals(password)) {
            System.out.println("AuthModule: Користувач авторизувався");
            EventManager.getInstance().notifyEvent("USER_LOGIN");
        } else {
            System.out.println("AuthModule: Помилка доступу");
            EventManager.getInstance().notifyEvent("ACCESS_DENIED");
        }
    }

    public void logout() {
        System.out.println("AuthModule: Користувач вийшов");
        EventManager.getInstance().notifyEvent("USER_LOGOUT");
    }
}
