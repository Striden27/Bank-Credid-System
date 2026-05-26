package models;


public class CreditApplication {

    private int id;
    private int clientId;
    private int employeeId;
    private double amount;
    private double interestRate;
    private int  termMonths;
    private String purpose;
    private String status;
    private String createdAt;

    private String clientName;
    private String employeeName;

    public CreditApplication(int clientId, int employeeId, double amount,
                              double interestRate, int termMonths, String purpose) {
        this.clientId = clientId;
        this.employeeId = employeeId;
        this.amount = amount;
        this.interestRate = interestRate;
        this.termMonths = termMonths;
        this.purpose = purpose;
        this.status = "new";
    }

    public CreditApplication(int id, int clientId, int employeeId, double amount,
                              double interestRate, int termMonths, String purpose,
                              String status, String createdAt,
                              String clientName, String employeeName) {
        this.id = id;
        this.clientId = clientId;
        this.employeeId = employeeId;
        this.amount = amount;
        this.interestRate = interestRate;
        this.termMonths = termMonths;
        this.purpose = purpose;
        this.status = status;
        this.createdAt = createdAt;
        this.clientName = clientName;
        this.employeeName = employeeName;
    }

    // Геттеры
    public int    getId()           { return id; }
    public int    getClientId()     { return clientId; }
    public int    getEmployeeId()   { return employeeId; }
    public double getAmount()       { return amount; }
    public double getInterestRate() { return interestRate; }
    public int    getTermMonths()   { return termMonths; }
    public String getPurpose()      { return purpose; }
    public String getStatus()       { return status; }
    public String getCreatedAt()    { return createdAt; }
    public String getClientName()   { return clientName; }
    public String getEmployeeName() { return employeeName; }

    // Сеттеры
    public void setId(int id)                  { this.id = id; }
    public void setClientId(int v)             { this.clientId = v; }
    public void setEmployeeId(int v)           { this.employeeId = v; }
    public void setAmount(double v)            { this.amount = v; }
    public void setInterestRate(double v)      { this.interestRate = v; }
    public void setTermMonths(int v)           { this.termMonths = v; }
    public void setPurpose(String v)           { this.purpose = v; }
    public void setStatus(String v)            { this.status = v; }
    public void setCreatedAt(String v)         { this.createdAt = v; }
    public void setClientName(String v)        { this.clientName = v; }
    public void setEmployeeName(String v)      { this.employeeName = v; }


    public String getStatusRu() {
        return switch (status) {
            case "new"      -> "Новая";
            case "approved" -> "Одобрена";
            case "rejected" -> "Отклонена";
            case "issued"   -> "Выдан";
            default         -> status;
        };
    }
}
