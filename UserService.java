import java.util.ArrayList;

public class UserService {

    private ArrayList<User> users = new ArrayList<>();

    public void addUser(String login, String password)
    {
        users.add(new User(login, password));
        System.out.println("Пользователь добавлен.");
    }

    public void deleteUser(String login)
    {

        users.removeIf(u -> u.getLogin().equals(login));
        System.out.println("Готово.");
    }

    public boolean userExists(String login)
    {
        return users.stream().anyMatch(u -> u.getLogin().equals(login));
    }

    public void changeLogin(String oldLogin, String newLogin)
    {
        for (User u : users)
        {
            if (u.getLogin().equals(oldLogin))
            {
                u.setLogin(newLogin);
                System.out.println("Логин изменён.");
                return;
            }
        }
        System.out.println("Пользователь не найден.");
    }

    public void changePassword(String login, String password)
    {
        for (User u : users)
        {
            if (u.getLogin().equals(login)) {
                u.setPassword(password);
                System.out.println("Пароль изменён.");
                return;
            }
        }
        System.out.println("Пользователь не найден.");
    }
}