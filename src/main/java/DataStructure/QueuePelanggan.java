package DataStructure;

import java.util.LinkedList;
import java.util.Queue;

public class QueuePelanggan {

    public static Queue<String> antrian =
            new LinkedList<>();

    private static int nomor = 1;

    public static void tambahAntrian() {

        String kode =
                String.format(
                        "P%03d",
                        nomor++);

        antrian.add(kode);
    }

}
