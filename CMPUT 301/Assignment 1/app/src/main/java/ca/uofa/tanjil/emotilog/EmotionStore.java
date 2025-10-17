package ca.uofa.tanjil.emotilog;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.*;

public class EmotionStore {
    private static final String PREFS = "emoti_store";
    private static final String KEY_EVENTS = "events_json";

    private static EmotionStore INSTANCE;
    private final SharedPreferences prefs;
    private final List<EmotionEvent> events = new ArrayList<>();

    private EmotionStore(Context ctx) {
        prefs = ctx.getApplicationContext().getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        load();
    }

    public static synchronized EmotionStore get(Context ctx) {
        if (INSTANCE == null) INSTANCE = new EmotionStore(ctx);
        return INSTANCE;
    }

    public synchronized void log(String key, String label) {
        events.add(new EmotionEvent(key, label, System.currentTimeMillis()));
        save();
    }

    public synchronized List<EmotionEvent> getAll() {
        List<EmotionEvent> copy = new ArrayList<>(events);
        Collections.reverse(copy);
        return copy;
    }

    public synchronized List<SummaryRow> getTodaySummary() {
        String today = dayKey(System.currentTimeMillis());
        Map<String, SummaryRow> map = new LinkedHashMap<>();
        for (EmotionEvent e : events) {
            if (dayKey(e.getTimestampMs()).equals(today)) {
                SummaryRow prev = map.get(e.getKey());
                if (prev == null) {
                    map.put(e.getKey(), new SummaryRow(e.getKey(), e.getLabel(), 1));
                } else {
                    map.put(e.getKey(), new SummaryRow(prev.getKey(), prev.getLabel(), prev.getCount() + 1));
                }
            }
        }
        return new ArrayList<>(map.values());
    }

    private void load() {
        events.clear();
        String json = prefs.getString(KEY_EVENTS, "[]");
        try {
            JSONArray arr = new JSONArray(json);
            for (int i = 0; i < arr.length(); i++) {
                JSONObject o = arr.getJSONObject(i);
                events.add(new EmotionEvent(
                        o.getString("key"),
                        o.getString("label"),
                        o.getLong("ts")));
            }
        } catch (Exception ignored) { }
    }

// This function below is built with the help of openai :
// "How to iterate over a List(EmotionEvent in this case) and build
// a JSONArray whose objects have fields "key", "label", and "ts"."
    private void save() {
        JSONArray arr = new JSONArray();
        try {
            for (EmotionEvent e : events) {
                JSONObject o = new JSONObject();
                o.put("key", e.getKey());
                o.put("label", e.getLabel());
                o.put("ts", e.getTimestampMs());
                arr.put(o);
            }
            prefs.edit().putString(KEY_EVENTS, arr.toString()).apply();
        } catch (Exception ignored) { }
    }

    private static String dayKey(long ms) {
        return new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
                .format(new Date(ms));
    }
}
