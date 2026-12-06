package com.example.takedata;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText TextBox = findViewById(R.id.textbox);
        Button Button = findViewById(R.id.submitbutton);
        TextView TextView = findViewById(R.id.textview);

        Button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String Text = TextBox.getText().toString();
                TextView.setText(Text);
            }
        });
    }
}