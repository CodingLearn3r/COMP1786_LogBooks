package com.example.comp1786_logbook2_gcs240217;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.comp1786_logbook2_gcs240217.Packages.Event;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.google.android.material.textfield.TextInputEditText;

import java.util.Calendar;
import java.util.Locale;

public class AddEventFragment extends BottomSheetDialogFragment {
    private TextInputEditText etEventName, etDescription, etLocation, etDate, etOrganiser;
    private Spinner spinnerEventType;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_add_event, container, false);

        etEventName = view.findViewById(R.id.etEventName);
        etDescription = view.findViewById(R.id.etDescription);
        etLocation = view.findViewById(R.id.etLocation);
        etDate = view.findViewById(R.id.etDate);
        etOrganiser = view.findViewById(R.id.etOrganiser);
        spinnerEventType = view.findViewById(R.id.spinnerEventType);
        Button btnSave = view.findViewById(R.id.btnSave);

        // Setup Event Type Spinner
        String[] eventTypes = new String[]{"Conference", "Workshop", "Seminar", "Social", "Other"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_item, eventTypes);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerEventType.setAdapter(adapter);

        // Setup Date Picker
        etDate.setOnClickListener(v -> {
            Calendar calendar = Calendar.getInstance();
            int year = calendar.get(Calendar.YEAR);
            int month = calendar.get(Calendar.MONTH);
            int day = calendar.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog datePickerDialog = new DatePickerDialog(requireContext(), (view1, year1, month1, dayOfMonth) -> {
                String formattedDate = String.format(Locale.getDefault(), "%02d/%02d/%d", dayOfMonth, (month1 + 1), year1);
                etDate.setText(formattedDate);
            }, year, month, day);
            datePickerDialog.show();
        });

        btnSave.setOnClickListener(v -> {
            String name = etEventName.getText() != null ? etEventName.getText().toString().trim() : "";
            String description = etDescription.getText() != null ? etDescription.getText().toString().trim() : "";
            String location = etLocation.getText() != null ? etLocation.getText().toString().trim() : "";
            String date = etDate.getText() != null ? etDate.getText().toString().trim() : "";
            String organiser = etOrganiser.getText() != null ? etOrganiser.getText().toString().trim() : "";
            String type = spinnerEventType.getSelectedItem() != null ? spinnerEventType.getSelectedItem().toString() : "";

            if (name.isEmpty()) {
                etEventName.setError("Name is required");
                return;
            }

            // Create Event object and pass it back via Fragment Result API
            Event event = new Event(name, description, date, location, organiser, type);
            Bundle result = new Bundle();
            result.putSerializable("eventObj", event);
            getParentFragmentManager().setFragmentResult("eventRequestKey", result);

            Toast.makeText(getContext(), "Event saved: " + name, Toast.LENGTH_SHORT).show();
            dismiss(); // Close bottom sheet
        });

        return view;
    }
}
