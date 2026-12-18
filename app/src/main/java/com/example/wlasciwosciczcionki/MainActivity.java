package com.example.wlasciwosciczcionki;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    int id = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


    SeekBar slider = findViewById(R.id.slider);
    TextView text = findViewById(R.id.text);
    Button button = findViewById(R.id.button);
    String[] greetings = new String[]{
            "Dzień dobry",
            "Buenos dias",
            "Good morning"
    };

    button.setOnClickListener(
            new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    if (id != 3) {
                        id++;
                    } else {
                        id = 0;
                    }

                    text.setText(greetings[id]);
                }
            }
    );


    }
}