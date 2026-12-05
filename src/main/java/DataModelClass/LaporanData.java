package DataModelClass;

import GUI_CLASS.TransaksiGUI;
import DataStructure.StackRiwayat;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

public class LaporanData {

    private static final Path FILE = Paths.get("laporan.txt");

    // Teks dibuat aman (struk punya banyak baris) dengan Base64
    private static String enc(String s) {
        return Base64.getEncoder()
                .encodeToString(s.getBytes(StandardCharsets.UTF_8));
    }

    private static String dec(String s) {
        return new String(
                Base64.getDecoder().decode(s),
                StandardCharsets.UTF_8);
    }

    public static void simpan() {

        List<String> baris = new ArrayList<>();

        baris.add("TOTAL;" + TransaksiGUI.totalPendapatan);

        for (LaporanItem item : TransaksiGUI.daftarLaporan) {
            baris.add(
                    "LAPORAN;"
                            + enc(item.getNamaBarang()) + ";"
                            + item.getStokAwal() + ";"
                            + item.getTerjual() + ";"
                            + item.getStokAkhir()
            );
        }

        // urutan Stack dari bawah ke atas
        for (String struk : StackRiwayat.riwayat) {
            baris.add("RIWAYAT;" + enc(struk));
        }

        try {
            Files.write(FILE, baris, StandardCharsets.UTF_8);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void muat() {

        if (!Files.exists(FILE)) {
            return;
        }

        try {
            List<String> baris =
                    Files.readAllLines(FILE, StandardCharsets.UTF_8);

            TransaksiGUI.daftarLaporan.clear();
            StackRiwayat.riwayat.clear();
            TransaksiGUI.totalPendapatan = 0;

            for (String b : baris) {

                String[] p = b.split(";");

                switch (p[0]) {

                    case "TOTAL" ->
                            TransaksiGUI.totalPendapatan =
                                    Integer.parseInt(p[1]);

                    case "LAPORAN" ->
                            TransaksiGUI.daftarLaporan.add(
                                    new LaporanItem(
                                            dec(p[1]),
                                            Integer.parseInt(p[2]),
                                            Integer.parseInt(p[3]),
                                            Integer.parseInt(p[4])
                                    )
                            );

                    case "RIWAYAT" ->
                            StackRiwayat.riwayat.push(dec(p[1]));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}