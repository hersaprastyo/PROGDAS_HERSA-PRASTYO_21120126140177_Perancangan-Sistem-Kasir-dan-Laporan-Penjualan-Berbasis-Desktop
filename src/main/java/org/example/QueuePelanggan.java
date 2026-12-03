package org.example;

import java.util.LinkedList;
import java.util.Queue;

public class QueuePelanggan {

    private Queue<String> antrian
            = new LinkedList<>();

    public void tambah(String nama) {
        antrian.add(nama);
    }

    public String layani() {
        return antrian.poll();
    }
}
