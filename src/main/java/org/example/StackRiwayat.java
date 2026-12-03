package org.example;

import java.util.Stack;

public class StackRiwayat {

    private Stack<String> riwayat = new Stack<>();

    public void tambah(String data) {
        riwayat.push(data);
    }

    public String undo() {
        if(!riwayat.isEmpty())
            return riwayat.pop();

        return "Kosong";
    }
}