package com.example.a20_16;

import androidx.appcompat.app.AppCompatActivity;
import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    Button btnPickDate, btnPickTime, btnConfirm;
    TextView textResult;

    int selectedYear, selectedMonth, selectedDay;
    int selectedHour, selectedMinute;

    boolean dateSelected = false;
    boolean timeSelected = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnPickDate = findViewById(R.id.btnPickDate);
        btnPickTime = findViewById(R.id.btnPickTime);
        btnConfirm = findViewById(R.id.btnConfirm);
        textResult = findViewById(R.id.textResult);

        btnPickDate.setOnClickListener(v -> openDatePicker());
        btnPickTime.setOnClickListener(v -> openTimePicker());

        btnConfirm.setOnClickListener(v -> {
            if (!dateSelected || !timeSelected) {
                textResult.setText("Please select both date and time.");
                return;
            }

            String msg = "Appointment Scheduled on " +
                    selectedDay + "/" + (selectedMonth + 1) + "/" + selectedYear +
                    " at " + selectedHour + ":" + String.format("%02d", selectedMinute);

            textResult.setText(msg);
        });
    }

    private void openDatePicker() {
        Calendar c = Calendar.getInstance();

        DatePickerDialog dp = new DatePickerDialog(
                this,
                (view, year, month, dayOfMonth) -> {
                    selectedYear = year;
                    selectedMonth = month;
                    selectedDay = dayOfMonth;
                    dateSelected = true;

                    btnPickDate.setText("Date: " + dayOfMonth + "/" + (month + 1) + "/" + year);
                },
                c.get(Calendar.YEAR),
                c.get(Calendar.MONTH),
                c.get(Calendar.DAY_OF_MONTH)
        );

        dp.show();
    }

    private void openTimePicker() {
        Calendar c = Calendar.getInstance();

        TimePickerDialog tp = new TimePickerDialog(
                this,
                (view, hourOfDay, minute) -> {
                    selectedHour = hourOfDay;
                    selectedMinute = minute;
                    timeSelected = true;

                    btnPickTime.setText("Time: " + hourOfDay + ":" + String.format("%02d", minute));
                },
                c.get(Calendar.HOUR_OF_DAY),
                c.get(Calendar.MINUTE),
                true
        );

        tp.show();
    }
}
