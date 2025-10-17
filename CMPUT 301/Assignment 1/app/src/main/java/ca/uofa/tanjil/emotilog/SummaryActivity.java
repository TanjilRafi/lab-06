package ca.uofa.tanjil.emotilog;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class SummaryActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.logged_events);

        findViewById(R.id.btn_back).setOnClickListener(v -> finish());
        ((TextView) findViewById(R.id.txt_title)).setText("Today's Summary");


        RecyclerView rv = findViewById(R.id.recycler_events);
        rv.setLayoutManager(new LinearLayoutManager(this));
        rv.setAdapter(new SummaryAdapter(EmotionStore.get(this).getTodaySummary()));
        setTitle("Today's Summary");
    }
}
