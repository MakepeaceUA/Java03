import java.util.Scanner;

public class Main {

    private static Scanner scanner = new Scanner(System.in);
    private static UserService userService = new UserService();

    public static void main(String[] args) {
        while (true) {
            ConsoleUI.printMenu();
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    ConsoleUI.addUser(scanner, userService);
                    break;
                case "2":
                    ConsoleUI.deleteUser(scanner, userService);
                    break;
                case "3":
                    ConsoleUI.checkUser(scanner, userService);
                    break;
                case "4":
                    ConsoleUI.changeLogin(scanner, userService);
                    break;
                case "5":
                    ConsoleUI.changePassword(scanner, userService);
                    break;
                case "0":
                    System.out.println("Выход из программы...");
                    return;
                default:
                    System.out.println("Неверный выбор.");
            }
        }
    }
}
