package models;


public class Client {

    private int id;
    private String fullName;
    private String passport;
    private String phone;
    private String email;
    private String birthDate;
    private String address;

    public Client(String fullName, String passport, String phone, String email, String birthDate, String address) {
        this.fullName = fullName;
        this.passport = passport;
        this.phone = phone;
        this.email = email;
        this.birthDate = birthDate;
        this.address = address;
    }

    public Client(int id, String fullName, String passport, String phone,
                  String email, String birthDate, String address) {
        this.id = id;
        this.fullName = fullName;
        this.passport = passport;
        this.phone = phone;
        this.email = email;
        this.birthDate = birthDate;
        this.address = address;
    }
    //Геттеры
    public int    getId()        { return id; }
    public String getFullName()  { return fullName; }
    public String getPassport()  { return passport; }
    public String getPhone()     { return phone; }
    public String getEmail()     { return email; }
    public String getBirthDate() { return birthDate; }
    public String getAddress()   { return address; }

    // Сеттеры
    public void setId(int id)              { this.id = id; }
    public void setFullName(String v)      { this.fullName = v; }
    public void setPassport(String v)      { this.passport = v; }
    public void setPhone(String v)         { this.phone = v; }
    public void setEmail(String v)         { this.email = v; }
    public void setBirthDate(String v)     { this.birthDate = v; }
    public void setAddress(String v)       { this.address = v; }

    @Override
    public String toString() {
        return fullName + " (" + passport + ")";
    }
}
