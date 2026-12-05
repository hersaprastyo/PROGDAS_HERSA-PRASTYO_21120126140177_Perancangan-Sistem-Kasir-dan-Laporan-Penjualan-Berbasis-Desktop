package UserClass;

public class Kasir extends User {

    public Kasir(String username) {
        super(username);
    }

    @Override
    public String getRole() {
        return "Kasir";
    }
}
