public class User {
    private String login;
    private String password;

    public User(String log, String pass)
    {
        login = log;
        password = pass;
    }
    public String getLogin()
    {
        return login;
    }

    public void setLogin(String log)
    {
        login = log;
    }

    public String getPassword()
    {
        return password;
    }

    public void setPassword(String pass)
    {
        password = pass;
    }

    @Override
    public String toString() {
        return "User{login='" + login + "'}";
    }
}