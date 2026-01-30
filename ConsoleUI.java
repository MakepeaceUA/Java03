public class ConsoleUI {

    public static void printMenu()
    {
        System.out.println("""
                1. Добавить пользователя
                2. Удалить пользователя
                3. Проверить пользователя
                4. Изменить логин
                5. Изменить пароль
                0. Выход
                """);
        System.out.print("Выбор: ");
    }

    public static void addUser(java.util.Scanner scanner, UserService service)
    {
        System.out.print("Логин: ");
        String login = scanner.nextLine();
        System.out.print("Пароль: ");
        String password = scanner.nextLine();
        service.addUser(login, password);
    }

    public static void deleteUser(java.util.Scanner scanner, UserService service)
    {
        System.out.print("Логин: ");
        service.deleteUser(scanner.nextLine());
    }

    public static void checkUser(java.util.Scanner scanner, UserService service)
    {
        System.out.print("Логин: ");
        boolean exists = service.userExists(scanner.nextLine());
        System.out.println(exists ? "Пользователь найден." : "Пользователь не найден.");
    }

    public static void changeLogin(java.util.Scanner scanner, UserService service)
    {
        System.out.print("Старый логин: ");
        String oldLogin = scanner.nextLine();
        System.out.print("Новый логин: ");
        String newLogin = scanner.nextLine();
        service.changeLogin(oldLogin, newLogin);
    }

    public static void changePassword(java.util.Scanner scanner, UserService service)
    {
        System.out.print("Логин: ");
        String login = scanner.nextLine();
        System.out.print("Новый пароль: ");
        String password = scanner.nextLine();
        service.changePassword(login, password);
    }
}