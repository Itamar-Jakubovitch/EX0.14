package com.example.ex014;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioButton;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etStart, etStep;
    RadioButton rbDec, rbBin, rbHex;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etStart = findViewById(R.id.etStart);
        etStep = findViewById(R.id.etStep);
        rbDec = findViewById(R.id.rbDec);
        rbBin = findViewById(R.id.rbBin);
        rbHex = findViewById(R.id.rbHex);
    }

    public void goNext(View view) {
        int start = Integer.parseInt(etStart.getText().toString());
        int step = Integer.parseInt(etStep.getText().toString());

        String base = "DEC";
        if (rbBin.isChecked()) {
            base = "BIN";
        } else if (rbHex.isChecked()) {
            base = "HEX";
        }

        Intent intent = new Intent(this, SecondActivity.class);
        intent.putExtra("start", start);
        intent.putExtra("step", step);
        intent.putExtra("base", base);
        startActivity(intent);
    }
}