package click.mevi.dev.PlaceholderAPI.api.objects;

import java.util.HashMap;

public class PlaceholderContext {
    private final HashMap<String, Object> values = new HashMap<>();

    public void set(String key, Object value) {
        values.put(key, value);
    }
    public Object get(String key) {
        return values.get(key);
    }
}
