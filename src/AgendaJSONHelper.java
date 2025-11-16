import org.json.JSONArray;
import org.json.JSONObject;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class AgendaJSONHelper {

    public static final String FILE_NAME = "agenda.json";

    // ===== LOAD DATA =====
    public static List<Agenda> loadAgenda() {
        List<Agenda> list = new ArrayList<>();

        File file = new File(FILE_NAME);
        if (!file.exists()) return list;

        try {
            BufferedReader br = new BufferedReader(new FileReader(file));
            StringBuilder sb = new StringBuilder();
            String line;

            while ((line = br.readLine()) != null)
                sb.append(line);

            JSONArray arr = new JSONArray(sb.toString());

            for (int i = 0; i < arr.length(); i++) {
                JSONObject obj = arr.getJSONObject(i);

                Agenda a = new Agenda(
                        obj.getString("judul"),
                        obj.getString("tanggal"),
                        obj.getString("prioritas"),
                        obj.getString("deskripsi")
                );

                list.add(a);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // ===== SAVE DATA =====
    public static void saveAgenda(List<Agenda> list) {
        JSONArray arr = new JSONArray();

        for (Agenda a : list) {
            JSONObject o = new JSONObject();
            o.put("judul", a.getJudul());
            o.put("tanggal", a.getTanggal());
            o.put("prioritas", a.getPrioritas());
            o.put("deskripsi", a.getDeskripsi());
            arr.put(o);
        }

        try (FileWriter fw = new FileWriter(FILE_NAME)) {
            fw.write(arr.toString(4));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
