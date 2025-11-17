package com.example.s72593_lab3_task1;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.os.Handler; // Needed for the delayed Toast in clearText

public class MainActivity extends AppCompatActivity {

    private EditText edtName; // [cite: 46]
    private TextView txtResult; // [cite: 47]

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState); // [cite: 51]
        setContentView(R.layout.activity_main); // [cite: 51]

        // Link UI objects
        edtName = findViewById(R.id.edtName); // [cite: 52]
        txtResult = findViewById(R.id.txtResult); // [cite: 53]
    }

    // Method linked to the "Say Hello" XML button 
    public void sayHello(View view) {
        String name = edtName.getText().toString().trim(); // [cite: 56]

        if (name.isEmpty()) { // [cite: 57]
            Toast.makeText(this, R.string.enter_your_name, Toast.LENGTH_SHORT).show(); // [cite: 58, 59]
        } else {
            txtResult.setText(getString(R.string.hello, name)); // [cite: 61]
        }
    }

    // NEW Method linked to the "Clear" XML button (Requirement 6.c)
    public void clearText(View view) {
        // i. Clear edtName 
        edtName.setText("");

        // ii. Clear txtResult 
        txtResult.setText("");

        // iii. Called Toast with message "Cleared" in 2 seconds 
        // We use a Handler to delay the Toast message.
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                Toast.makeText(MainActivity.this, "Cleared", Toast.LENGTH_SHORT).show();
            }
        }, 2000); // 2000 milliseconds = 2 seconds
    }
}