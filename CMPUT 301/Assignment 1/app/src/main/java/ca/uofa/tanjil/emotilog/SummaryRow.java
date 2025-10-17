package ca.uofa.tanjil.emotilog;

public class SummaryRow {
    private final String key;
    private final String label;
    private final int count;

    public SummaryRow(String key, String label, int count) {
        this.key = key;
        this.label = label;
        this.count = count;
    }

    public String getKey() { return key; }
    public String getLabel() { return label; }
    public int getCount() { return count; }
}
