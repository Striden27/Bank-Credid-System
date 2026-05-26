package utils;

import models.Employee;


public class Session {

    private static Session instance = null;
    private Employee currentEmployee = null;

    private Session() {}

    public static Session getInstance() {
        if (instance == null) {
            instance = new Session();
        }
        return instance;
    }

    public void setCurrentEmployee(Employee emp) {
        this.currentEmployee = emp;
    }

    public Employee getCurrentEmployee() {
        return currentEmployee;
    }

    public boolean isAdmin() {
        return currentEmployee != null && "admin".equals(currentEmployee.getRole());
    }

    public void logout() {
        this.currentEmployee = null;
    }
}
