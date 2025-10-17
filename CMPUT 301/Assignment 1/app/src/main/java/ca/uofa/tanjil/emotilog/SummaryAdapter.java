package ca.uofa.tanjil.emotilog;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class SummaryAdapter extends RecyclerView.Adapter<SummaryAdapter.VH> {
    private final List<SummaryRow> data;

    public SummaryAdapter(List<SummaryRow> data) {
        this.data = data;
    }

    static class VH extends RecyclerView.ViewHolder {
        TextView name, count;
        VH(@NonNull View v) {
            super(v);
            name  = v.findViewById(R.id.txt_emotion_name);
            count = v.findViewById(R.id.txt_count);
        }
    }

    @NonNull @Override public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.row_summary, parent, false);
        return new VH(v);
    }

    @Override public void onBindViewHolder(@NonNull VH h, int position) {
        SummaryRow r = data.get(position);
        h.name.setText(r.getLabel());
        h.count.setText(String.valueOf(r.getCount()));
    }

    @Override public int getItemCount() { return data.size(); }
}
