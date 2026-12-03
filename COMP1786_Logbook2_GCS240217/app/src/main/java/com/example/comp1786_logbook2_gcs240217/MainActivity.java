package com.example.comp1786_logbook2_gcs240217;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.example.comp1786_logbook2_gcs240217.Packages.Event;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button btnAdd = findViewById(R.id.btnAdd);
        btnAdd.setOnClickListener(v -> {
            AddEventFragment addEventFragment = new AddEventFragment();
            addEventFragment.show(getSupportFragmentManager(), "AddEventFragment");
        });

        LinearLayout eventContainer = findViewById(R.id.eventContainer);

        getSupportFragmentManager().setFragmentResultListener("eventRequestKey", this, (requestKey, bundle) -> {
            Event event;
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                event = bundle.getSerializable("eventObj", Event.class);
            } else {
                @SuppressWarnings("deprecation")
                Event temp = (Event) bundle.getSerializable("eventObj");
                event = temp;
            }
            if (event != null) {
                View eventCard = getLayoutInflater().inflate(android.R.layout.simple_list_item_2, eventContainer, false);
                TextView text1 = eventCard.findViewById(android.R.id.text1);
                TextView text2 = eventCard.findViewById(android.R.id.text2);

                text1.setText(String.format(Locale.getDefault(), "%s (%s)", event.getName(), event.getType()));
                text2.setText(String.format(Locale.getDefault(), "%s | %s | By %s", event.getDate(), event.getLocation(), event.getOrganiser()));

                eventContainer.addView(eventCard);
            }
        });
    }
}