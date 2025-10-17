package ca.uofa.tanjil.emotilog;

public class EmotionEvent {
    private final String key;
    private final String label;
    private final long timestampMs;

    public EmotionEvent(String key, String label, long timestampMs) {
        this.key = key;
        this.label = label;
        this.timestampMs = timestampMs;
    }

    public String getKey() { return key; }
    public String getLabel() { return label; }
    public long getTimestampMs() { return timestampMs; }
}
