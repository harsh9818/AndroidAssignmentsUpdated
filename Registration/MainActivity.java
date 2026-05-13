package com.example.practice3;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText etName;
    Spinner spinnerSubject;
    RadioGroup rgGender;
    CheckBox cbSSC, cbHSC, cbGrad;
    Button btnSave, btnShow;
    TextView tvResult;
    String savedName = "", savedSubject = "",
           savedGender = "", savedQual = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etName         = findViewById(R.id.etName);
        spinnerSubject = findViewById(R.id.spinnerSubject);
        rgGender       = findViewById(R.id.rgGender);
        cbSSC          = findViewById(R.id.cbSSC);
        cbHSC          = findViewById(R.id.cbHSC);
        cbGrad         = findViewById(R.id.cbGrad);
        btnSave        = findViewById(R.id.btnSave);
        btnShow        = findViewById(R.id.btnShow);
        tvResult       = findViewById(R.id.tvResult);

        String[] subjects = {"Android", "DBMS", "CN", "OS", "AI"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, subjects);
        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item);
        spinnerSubject.setAdapter(adapter);

        btnSave.setOnClickListener(v -> saveData());
        btnShow.setOnClickListener(v -> showData());
    }

    private void saveData() {
        savedName    = etName.getText().toString().trim();
        savedSubject = spinnerSubject.getSelectedItem().toString();
        int id = rgGender.getCheckedRadioButtonId();
        RadioButton rb = findViewById(id);
        savedGender = rb != null ? rb.getText().toString() : "Not selected";
        savedQual = "";
        if (cbSSC.isChecked())  savedQual += "SSC ";
        if (cbHSC.isChecked())  savedQual += "HSC ";
        if (cbGrad.isChecked()) savedQual += "Graduation";
        if (savedQual.isEmpty()) savedQual = "None";
        if (savedName.isEmpty()) {
            Toast.makeText(this, "Please enter name",
                    Toast.LENGTH_SHORT).show();
            return;
        }
        Toast.makeText(this, "Data Saved!", Toast.LENGTH_SHORT).show();
    }

    private void showData() {
        if (savedName.isEmpty()) {
            Toast.makeText(this, "Please save data first!",
                    Toast.LENGTH_SHORT).show();
            return;
        }
        tvResult.setText(
            "Name          : " + savedName    + "\n" +
            "Subject       : " + savedSubject + "\n" +
            "Gender        : " + savedGender  + "\n" +
            "Qualification : " + savedQual);
    }
}