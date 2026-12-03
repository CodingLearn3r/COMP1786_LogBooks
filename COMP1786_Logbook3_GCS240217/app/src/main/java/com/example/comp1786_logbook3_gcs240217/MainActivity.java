package com.example.comp1786_logbook3_gcs240217;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.comp1786_logbook3_gcs240217.Packages.Event;

import java.util.List;

public class MainActivity extends AppCompatActivity implements EventAdapter.OnEventClickListener {

    private DatabaseHelper dbHelper;
    private EventAdapter adapter;
    private TextView tvEmptyState;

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

        dbHelper = new DatabaseHelper(this);

        RecyclerView recyclerView = findViewById(R.id.recyclerViewEvents);
        tvEmptyState = findViewById(R.id.tvEmptyState);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new EventAdapter(this);
        recyclerView.setAdapter(adapter);

        Button btnAdd = findViewById(R.id.btnAdd);
        btnAdd.setOnClickListener(v -> {
            AddEventFragment addEventFragment = AddEventFragment.newInstance(null);
            addEventFragment.show(getSupportFragmentManager(), "AddEventFragment");
        });

        // Fragment Result Listener for Add/Edit
        getSupportFragmentManager().setFragmentResultListener("eventRequestKey", this, (requestKey, bundle) -> {
            Event event;
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                event = bundle.getSerializable("eventObj", Event.class);
            } else {
                @SuppressWarnings("deprecation")
                Event temp = (Event) bundle.getSerializable("eventObj");
                event = temp;
            }

            boolean isEdit = bundle.getBoolean("isEdit", false);

            if (event != null) {
                if (isEdit) {
                    dbHelper.updateEvent(event);
                } else {
                    dbHelper.insertEvent(event);
                }
                loadEventsFromDatabase();
            }
        });

        loadEventsFromDatabase();
    }

    private void loadEventsFromDatabase() {
        List<Event> events = dbHelper.getAllEvents();
        adapter.setEventList(events);

        if (events.isEmpty()) {
            tvEmptyState.setVisibility(View.VISIBLE);
        } else {
            tvEmptyState.setVisibility(View.GONE);
        }
    }

    @Override
    public void onEditClick(Event event) {
        AddEventFragment editFragment = AddEventFragment.newInstance(event);
        editFragment.show(getSupportFragmentManager(), "EditEventFragment");
    }

    @Override
    public void onDeleteClick(Event event) {
        new AlertDialog.Builder(this)
                .setTitle(R.string.deleteEvent)
                .setMessage(R.string.confirmDelete)
                .setPositiveButton("Delete", (dialog, which) -> {
                    dbHelper.deleteEvent(event.getId());
                    Toast.makeText(MainActivity.this, "Event deleted", Toast.LENGTH_SHORT).show();
                    loadEventsFromDatabase();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}
