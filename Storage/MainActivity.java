package com.example.practice8;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Environment;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.InputStreamReader;

public class MainActivity extends AppCompatActivity {

    EditText etInput;
    TextView tvOutput;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etInput  = findViewById(R.id.etInput);
        tvOutput = findViewById(R.id.tvOutput);

        Button btnInternalSave = findViewById(R.id.btnInternalSave);
        Button btnInternalLoad = findViewById(R.id.btnInternalLoad);
        Button btnExternalSave = findViewById(R.id.btnExternalSave);
        Button btnExternalLoad = findViewById(R.id.btnExternalLoad);

        btnInternalSave.setOnClickListener(v -> saveInternal());
        btnInternalLoad.setOnClickListener(v -> loadInternal());
        btnExternalSave.setOnClickListener(v -> saveExternal());
        btnExternalLoad.setOnClickListener(v -> loadExternal());

        if (ActivityCompat.checkSelfPermission(this,
                Manifest.permission.WRITE_EXTERNAL_STORAGE)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{
                        Manifest.permission.WRITE_EXTERNAL_STORAGE,
                        Manifest.permission.READ_EXTERNAL_STORAGE
                    }, 1);
        }
    }

    private void saveInternal() {
        try {
            FileOutputStream fos = openFileOutput(
                    "internal_data.txt", MODE_PRIVATE);
            fos.write(etInput.getText().toString().getBytes());
            fos.close();
            Toast.makeText(this, "Saved to Internal Storage",
                    Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toast.makeText(this, "Error: " + e.getMessage(),
                    Toast.LENGTH_SHORT).show();
        }
    }

    private void loadInternal() {
        try {
            FileInputStream fis = openFileInput("internal_data.txt");
            BufferedReader br = new BufferedReader(
                    new InputStreamReader(fis));
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) sb.append(line);
            br.close();
            tvOutput.setText("Internal: " + sb.toString());
        } catch (Exception e) {
            tvOutput.setText("No internal data found.");
        }
    }

    private void saveExternal() {
        if (!Environment.getExternalStorageState()
                .equals(Environment.MEDIA_MOUNTED)) {
            Toast.makeText(this, "External storage not available",
                    Toast.LENGTH_SHORT).show();
            return;
        }
        try {
            File file = new File(
                    getExternalFilesDir(null), "external_data.txt");
            FileOutputStream fos = new FileOutputStream(file);
            fos.write(etInput.getText().toString().getBytes());
            fos.close();
            Toast.makeText(this, "Saved to External Storage",
                    Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toast.makeText(this, "Error: " + e.getMessage(),
                    Toast.LENGTH_SHORT).show();
        }
    }

    private void loadExternal() {
        try {
            File file = new File(
                    getExternalFilesDir(null), "external_data.txt");
            BufferedReader br = new BufferedReader(new FileReader(file));
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) sb.append(line);
            br.close();
            tvOutput.setText("External: " + sb.toString());
        } catch (Exception e) {
            tvOutput.setText("No external data found.");
        }
    }
}