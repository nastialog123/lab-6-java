import java.util.HashMap;
public class Translator {
    private final HashMap<String, String> data = new HashMap<>();

    public Translator() {
        data.put("sun", "сонце");
        data.put("moon", "місяць");
        data.put("planet", "планета");
    }
    public void put(String en, String ua) {
        data.put(en.toLowerCase(), ua.toLowerCase());
    }
    public String get(String en) {
        return data.get(en.toLowerCase());
    }
    public void list() {
        data.forEach((e, u) -> System.out.println(e + " = " + u));
    }
    public String convert(String line) {
        String[] arr = line.toLowerCase().split("\\s+");
        StringBuilder out = new StringBuilder();

        for (String w : arr) {
            out.append(data.getOrDefault(w, w)).append(" ");
        }
        return out.toString().trim();
    }
}
