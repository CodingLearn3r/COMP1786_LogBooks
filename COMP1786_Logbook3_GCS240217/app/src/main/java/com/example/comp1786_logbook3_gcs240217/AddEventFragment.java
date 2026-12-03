package com.example.comp1786_logbook3_gcs240217;

import android.app.DatePickerDialog;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.comp1786_logbook3_gcs240217.Packages.Event;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.google.android.material.textfield.TextInputEditText;

import java.util.Calendar;
import java.util.Locale;

public class AddEventFragment extends BottomSheetDialogFragment {
    private static final String ARG_EVENT = "arg_event";

    private TextInputEditText etEventName, etDescription, etLocation, etDate, etOrganiser;
    private Spinner spinnerEventType, spinnerEventStatus;
    private TextView tvTitle;
    private Button btnSave;
    private Event existingEvent;

    public static AddEventFragment newInstance(@Nullable Event event) {
        AddEventFragment fragment = new AddEventFragment();
        if (event != null) {
            Bundle args = new Bundle();
            args.putSerializable(ARG_EVENT, event);
            fragment.setArguments(args);
        }
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_add_event, container, false);

        tvTitle = view.findViewById(R.id.tvAddEventTitle);
        etEventName = view.findViewById(R.id.etEventName);
        etDescription = view.findViewById(R.id.etDescription);
        etLocation = view.findViewById(R.id.etLocation);
        etDate = view.findViewById(R.id.etDate);
        etOrganiser = view.findViewById(R.id.etOrganiser);
        spinnerEventType = view.findViewById(R.id.spinnerEventType);
        spinnerEventStatus = view.findViewById(R.id.spinnerEventStatus);
        btnSave = view.findViewById(R.id.btnSave);

        // Setup Event Type Spinner
        String[] eventTypes = new String[]{"Conference", "Workshop", "Seminar", "Social", "Other"};
        ArrayAdapter<String> typeAdapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_item, eventTypes);
        typeAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerEventType.setAdapter(typeAdapter);

        // Setup Event Status Spinner
        String[] eventStatuses = new String[]{"Upcoming", "Completed", "Cancelled"};
        ArrayAdapter<String> statusAdapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_item, eventStatuses);
        statusAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerEventStatus.setAdapter(statusAdapter);

        // Check if editing existing event
        if (getArguments() != null) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                existingEvent = getArguments().getSerializable(ARG_EVENT, Event.class);
            } else {
                @SuppressWarnings("deprecation")
                Event temp = (Event) getArguments().getSerializable(ARG_EVENT);
                existingEvent = temp;
            }
        }

        if (existingEvent != null) {
            tvTitle.setText(R.string.editEventTitle);
            btnSave.setText(R.string.btnUpdate);

            etEventName.setText(existingEvent.getName());
            etDescription.setText(existingEvent.getDescription());
            etLocation.setText(existingEvent.getLocation());
            etDate.setText(existingEvent.getDate());
            etOrganiser.setText(existingEvent.getOrganiser());

            // Select matching type in spinner
            if (existingEvent.getType() != null) {
                for (int i = 0; i < eventTypes.length; i++) {
                    if (eventTypes[i].equalsIgnoreCase(existingEvent.getType())) {
                        spinnerEventType.setSelection(i);
                        break;
                    }
                }
            }

            // Select matching status in spinner
            if (existingEvent.getStatus() != null) {
                for (int i = 0; i < eventStatuses.length; i++) {
                    if (eventStatuses[i].equalsIgnoreCase(existingEvent.getStatus())) {
                        spinnerEventStatus.setSelection(i);
                        break;
                    }
                }
            }
        }

        // Setup Date Picker
        etDate.setOnClickListener(v -> {
            Calendar calendar = Calendar.getInstance();
            int year = calendar.get(Calendar.YEAR);
            int month = calendar.get(Calendar.MONTH);
            int day = calendar.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog datePickerDialog = new DatePickerDialog(requireContext(), (view1, year1, month1, dayOfMonth) -> {
                String formattedDate = String.format(Locale.getDefault(), "%02d/%02d/%d", dayOfMonth, (month1 + 1), year1);
                etDate.setText(formattedDate);
                etDate.setError(null);
            }, year, month, day);
            datePickerDialog.show();
        });

        btnSave.setOnClickListener(v -> saveEvent());

        return view;
    }

    private void saveEvent() {
        String name = etEventName.getText() != null ? etEventName.getText().toString().trim() : "";
        String description = etDescription.getText() != null ? etDescription.getText().toString().trim() : "";
        String location = etLocation.getText() != null ? etLocation.getText().toString().trim() : "";
        String date = etDate.getText() != null ? etDate.getText().toString().trim() : "";
        String organiser = etOrganiser.getText() != null ? etOrganiser.getText().toString().trim() : "";
        String type = spinnerEventType.getSelectedItem() != null ? spinnerEventType.getSelectedItem().toString() : "";
        String status = spinnerEventStatus.getSelectedItem() != null ? spinnerEventStatus.getSelectedItem().toString() : "";

        // Input Validation
        boolean isValid = true;

        if (name.isEmpty()) {
            etEventName.setError("Event name is required");
            isValid = false;
        }

        if (date.isEmpty()) {
            etDate.setError("Date is required");
            isValid = false;
        }

        if (location.isEmpty()) {
            etLocation.setError("Location is required");
            isValid = false;
        }

        if (organiser.isEmpty()) {
            etOrganiser.setError("Organiser is required");
            isValid = false;
        }

        if (!isValid) {
            return;
        }

        Event event;
        if (existingEvent != null) {
            event = new Event(existingEvent.getId(), name, description, date, location, organiser, type, status);
        } else {
            event = new Event(name, description, date, location, organiser, type, status);
        }

        Bundle result = new Bundle();
        result.putSerializable("eventObj", event);
        result.putBoolean("isEdit", existingEvent != null);
        getParentFragmentManager().setFragmentResult("eventRequestKey", result);

        String message = existingEvent != null ? "Event updated: " + name : "Event saved: " + name;
        Toast.makeText(getContext(), message, Toast.LENGTH_SHORT).show();
        dismiss();
    }
}
