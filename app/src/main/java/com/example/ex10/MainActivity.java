package com.example.ex10;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText text;
    String ex="";
    double before =0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        text= findViewById(R.id.text);

    }

    public void calculateCurrent() {
        String stNum = text.getText().toString();

        if (stNum.isEmpty()) {
            return;
        }
        double num = Double.parseDouble(stNum);

        if (ex.equals("")) {
            before = num;
        } else if (ex.equals("+")) {
            before = before + num;
        } else if (ex.equals("-")) {
            before = before - num;
        } else if (ex.equals("*")) {
            before = before * num;
        } else if (ex.equals("/")) {
            if (num == 0) {
                text.setText("Error");
                return;
            }
            before = before / num;
        }

        text.setText("");
    }

    public void addClicked(View view) {
    }

    public void minousClicked(View view) {
    }

    public void mulClicked(View view) {
    }

    public void divClicked(View view) {
    }

    public void deleteClicked(View view) {
    }

    public void equalClicked(View view) {
    }
}