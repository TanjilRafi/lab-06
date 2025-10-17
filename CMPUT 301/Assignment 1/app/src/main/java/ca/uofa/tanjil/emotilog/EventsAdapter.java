package ca.uofa.tanjil.emotilog;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.text.SimpleDateFormat;
import java.util.*;

public class EventsAdapter extends RecyclerView.Adapter<EventsAdapter.VH> {
    private final List<EmotionEvent> data;
    private final SimpleDateFormat fmt =
            new SimpleDateFormat("yyyy-MM-dd hh:mm:ss a", Locale.getDefault());

    public EventsAdapter(List<EmotionEvent> data) {
        this.data = data;
    }

    static class VH extends RecyclerView.ViewHolder {
        TextView txtEmotion, txtTime;
        VH(@NonNull View v) {
            super(v);
            txtEmotion = v.findViewById(R.id.txt_emotion);
            txtTime = v.findViewById(R.id.txt_time);
        }
    }

    @NonNull @Override public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.row_event, parent, false);
        return new VH(v);
    }

    @Override public void onBindViewHolder(@NonNull VH h, int position) {
        EmotionEvent e = data.get(position);
        h.txtEmotion.setText(e.getLabel());
        h.txtTime.setText(fmt.format(new Date(e.getTimestampMs())));
    }

    @Override public int getItemCount() { return data.size(); }
}
