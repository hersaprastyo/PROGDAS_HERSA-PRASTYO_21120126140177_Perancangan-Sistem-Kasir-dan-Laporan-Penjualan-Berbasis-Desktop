package DataStorage;

import DataModelClass.Barang;
import GUI_CLASS.BarangGUI;

import java.io.*;

public class DataManager {

    private static final String FILE_NAME =
            "barang.txt";

    public static void simpanBarang() {

        try (PrintWriter writer =
                     new PrintWriter(
                             new FileWriter(FILE_NAME))) {

            for (Barang barang :
                    BarangGUI.daftarBarang) {

                writer.println(
                        barang.getKode() + "," +
                                barang.getNama() + "," +
                                barang.getHarga() + "," +
                                barang.getStok()
                );
            }

        }
        catch (IOException e) {

            e.printStackTrace();

        }

    }

    public static void loadBarang() {

        File file =
                new File(FILE_NAME);

        if (!file.exists()) {
            return;
        }

        BarangGUI.daftarBarang.clear();

        try (BufferedReader reader =
                     new BufferedReader(
                             new FileReader(file))) {

            String line;

            while ((line =
                    reader.readLine()) != null) {

                String[] data =
                        line.split(",");

                Barang barang =
                        new Barang(
                                data[0],
                                data[1],
                                Integer.parseInt(data[2]),
                                Integer.parseInt(data[3])
                        );

                BarangGUI.daftarBarang.add(
                        barang);
            }

        }
        catch (Exception e) {

            e.printStackTrace();

        }

    }
}
