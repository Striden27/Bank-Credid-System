package models;

public class Employee {

    private int id;
    private String fullName;
    private String login;
    private String password;
    private String role;

    public Employee(String fullName, String login, String password, String role) {
        this.fullName = fullName;
        this.login    = login;
        this.password = password;
        this.role     = role;
    }

    public Employee(int id, String fullName, String login, String password, String role) {
        this.id       = id;
        this.fullName = fullName;
        this.login    = login;
        this.password = password;
        this.role     = role;
    }

    // Геттеры
    public int    getId()       { return id; }
    public String getFullName() { return fullName; }
    public String getLogin()    { return login; }
    public String getPassword() { return password; }
    public String getRole()     { return role; }

    // Сеттеры
    public void setId(int id)             { this.id = id; }
    public void setFullName(String v)     { this.fullName = v; }
    public void setLogin(String v)        { this.login = v; }
    public void setPassword(String v)     { this.password = v; }
    public void setRole(String v)         { this.role = v; }

    @Override
    public String toString() {
        return fullName + " (" + role + ")";
    }
}
