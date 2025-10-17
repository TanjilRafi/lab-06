package ca.uofa.tanjil.emotilog;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ShowEmoticons extends AppCompatActivity {

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_main);

        bind(R.id.btn_happy,    "happy",    "🤣 Happy");
        bind(R.id.btn_sad,      "sad",      "😔 Sad");
        bind(R.id.btn_grateful, "grateful", "🥹 Grateful");
        bind(R.id.btn_angry,    "angry",    "😡 Angry");
        bind(R.id.btn_excited,  "excited",  "🤩 Excited");
        bind(R.id.btn_sick,     "sick",     "🤢 Sick");
        bind(R.id.btn_cold,     "cold",     "🥶 Feeling Cold");
        bind(R.id.btn_calm,     "calm",     "😌 Calm");
        bind(R.id.btn_shy,      "shy",      "🙈 Shy");

        findViewById(R.id.btn_show_events).setOnClickListener(v ->
                startActivity(new Intent(this, ShowEvents.class)));

        findViewById(R.id.btn_show_summary).setOnClickListener(v ->
                startActivity(new Intent(this, SummaryActivity.class)));
    }

    private void bind(int btnId, String key, String label) {
        Button b = findViewById(btnId);
        b.setOnClickListener((View v) -> {
            EmotionStore.get(this).log(key, label);
            Toast.makeText(this, "Logged: " + label, Toast.LENGTH_SHORT).show();
        });
    }
}
