package com.example.ex014;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    Spinner spinner;
    TextView tvInfo;
    int[] arr = new int[20];
    String[] shown = new String[20];

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        spinner = findViewById(R.id.spinnerSeries);
        tvInfo = findViewById(R.id.tvIdentity);

        int start = getIntent().getIntExtra("start", 0);
        int step = getIntent().getIntExtra("step", 1);
        String base = getIntent().getStringExtra("base");

        for (int i = 0; i < 20; i++) {
            arr[i] = start + i * step;
            if (base.equals("BIN")) {
                shown[i] = Integer.toBinaryString(arr[i]);
            } else if (base.equals("HEX")) {
                shown[i] = Integer.toHexString(arr[i]).toUpperCase();
            } else {
                shown[i] = "" + arr[i];
            }
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, shown);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);

        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int pos, long id) {
                int num = arr[pos];
                String evenOdd = (num % 2 == 0) ? "זוגי" : "אי-זוגי";
                int ones = Integer.bitCount(num);

                tvInfo.setText(
                        "DEC: " + num +
                                "\nBIN: " + Integer.toBinaryString(num) +
                                "\nHEX: " + Integer.toHexString(num).toUpperCase() +
                                "\n" + evenOdd +
                                "\nביטים דולקים: " + ones
                );
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });
    }

    public void goBack(View view) {
        finish();
    }
}