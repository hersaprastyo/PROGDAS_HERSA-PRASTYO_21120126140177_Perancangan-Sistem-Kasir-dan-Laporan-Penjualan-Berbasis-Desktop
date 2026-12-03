package org.example;

public class Admin extends User {

    public Admin(String nama) {
        super(nama);
    }

    @Override
    public String getRole() {
        return "Admin";
    }
}
