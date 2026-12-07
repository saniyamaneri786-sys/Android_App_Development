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

       EditText Textbox1=findViewById(R.id.textbox1);
       EditText Textbox2=findViewById(R.id.textbox2);
       Button check=findViewById(R.id.checkbutton);
       TextView textView=findViewById(R.id.textview);

        check.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String Text1=Textbox1.getText().toString();
                String Text2=Textbox2.getText().toString();

                if(Text1.equals(Text2)){
                    textView.setText("Content is Same!");
                }else{
                    textView.setText("Content is not same!");
                }
            }
        });
    }
}