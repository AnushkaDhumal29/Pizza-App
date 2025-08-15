package com.v2v.myapp;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {
    TextView nameText,sizeText,toppingText;
    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.second_activity);
         nameText = findViewById(R.id.name);
         sizeText = findViewById(R.id.size);
         toppingText = findViewById(R.id.topping);

        String name = getIntent().getStringExtra("username");
        String size = getIntent().getStringExtra("size");
        String quantity = getIntent().getStringExtra("quantity");
        String toppings = getIntent().getStringExtra("toppings");


        nameText.setText(" Name: " + name);
        sizeText.setText("Size × Quantity:\n" + size + " × " + quantity);
        toppingText.setText("Toppings:\n" + toppings);
    }

}

