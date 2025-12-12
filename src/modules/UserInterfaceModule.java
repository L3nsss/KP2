package modules;

import events.EventListener;

public class UserInterfaceModule implements EventListener {

    @Override
    public void onEvent(String event) {
        switch (event) {
            case "USER_LOGIN" -> System.out.println("UserInterface: Ласкаво просимо!");
            case "USER_LOGOUT" -> System.out.println("UserInterface: До побачення!");
            case "ACCESS_DENIED" -> System.out.println("UserInterface: Доступ заборонено!");
            default -> System.out.println("UserInterface: Отримано подію -> " + event);
        }
    }
}
