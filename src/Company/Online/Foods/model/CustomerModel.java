package Company.Online.Foods.model;

public class CustomerModel {

    private int id;
    private String username;
    private String phone;
    private String password;

    public CustomerModel() {
    }

    public CustomerModel(String username, String phone, String password) {
        this.username = username;
        this.phone = phone;
        this.password = password;
    }

    // getters & setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}