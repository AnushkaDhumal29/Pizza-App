package com.v2v.myapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    String usernameText, quantityText;
    RadioButton smallRB,mediumRB,largeRB;
    CheckBox cheeseCB,olivesCB,pepperCB,mushroomCB;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        EditText usernameET = findViewById(R.id.username);
        EditText quantityET = findViewById(R.id.quantity);
        smallRB = findViewById(R.id.rb1);
        mediumRB  = findViewById(R.id.rb2);
        largeRB = findViewById(R.id.rb3);

        cheeseCB = findViewById(R.id.cb1);
        olivesCB = findViewById(R.id.cb2);
        pepperCB = findViewById(R.id.cb3);
        mushroomCB = findViewById(R.id.cb4);

        Button button = findViewById(R.id.btn);

        button.setOnClickListener((View v) -> {
            usernameText = usernameET.getText().toString();
            quantityText = quantityET.getText().toString();
            String size = "";
            if (smallRB.isChecked())
                size = "Small";
            else if (mediumRB.isChecked())
                size = "Medium";
            else if (largeRB.isChecked())
                size = "Large";

            StringBuilder toppings = new StringBuilder();
            if (cheeseCB.isChecked())
                toppings.append("Extra Cheese, ");
            if (olivesCB.isChecked())
                toppings.append("Olives, ");
            if (pepperCB.isChecked())
                toppings.append("Bell Peppers, ");
            if (mushroomCB.isChecked())
                toppings.append("Mushrooms, ");


            Intent intent = new Intent(MainActivity.this, SecondActivity.class);


            intent.putExtra("username", usernameText);
            intent.putExtra("quantity", quantityText);
            intent.putExtra("size", size);
            intent.putExtra("toppings", toppings.toString());

            startActivity(intent);
        });
    }
}
