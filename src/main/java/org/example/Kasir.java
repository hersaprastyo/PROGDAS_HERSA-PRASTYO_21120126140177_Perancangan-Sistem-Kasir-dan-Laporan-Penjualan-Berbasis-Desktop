package org.example;

public class Kasir extends User {

    public Kasir(String nama) {
        super(nama);
    }

    @Override
    public String getRole() {
        return "Kasir";
    }
}
