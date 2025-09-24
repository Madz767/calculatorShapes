package com.example.calculatorshapes;

import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {


    Button btn_j_square;
    Button btn_j_rectangle;
    Button btn_j_circle;
    Button btn_j_triangle;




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


        btn_j_square = findViewById(R.id.btn_v_square);
        btn_j_rectangle = findViewById(R.id.btn_v_rectangle);
        btn_j_circle = findViewById(R.id.btn_v_circle);
        btn_j_triangle = findViewById(R.id.btn_v_triangle);




    }
}