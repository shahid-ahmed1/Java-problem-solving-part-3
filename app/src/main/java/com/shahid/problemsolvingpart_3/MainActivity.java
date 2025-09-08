package com.shahid.problemsolvingpart_3;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    Button button;
    EditText userInput;
    TextView textView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        button = findViewById(R.id.button);
        userInput = findViewById(R.id.userInput);
        textView = findViewById(R.id.textView);

        button.setOnClickListener(v -> {

            String StUserInput = userInput.getText().toString();
            if (StUserInput.length() >0){
                int IntUserInput =Integer.parseInt(StUserInput);
                if (IntUserInput == 1){
                    textView.setText("Sunday");
                } else if (IntUserInput == 2) {
                    textView.setText("Monday");
                }
                else if (IntUserInput == 3) {
                    textView.setText("Thusday");
                }
                 else if (IntUserInput == 4) {
                    textView.setText("Wednesday");
                }
                else if (IntUserInput == 5) {
                    textView.setText("Thusday");
                }
                else if (IntUserInput == 6) {
                    textView.setText("Friday");
                }
                else if (IntUserInput == 7) {
                    textView.setText("Saterday");
                }

            }
            else {
                Toast.makeText(this, "Please Enter a Number", Toast.LENGTH_SHORT).show();
            }

        });



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;



        });
    }
}