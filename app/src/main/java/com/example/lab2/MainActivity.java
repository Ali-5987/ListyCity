package com.example.lab2;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Arrays;

public class MainActivity extends AppCompatActivity {
    ListView cityList;
    Button addButton;
    Button deleteButton;
    Button confirmButton;
    EditText addCityEditText;
    ArrayAdapter<String> cityAdapter;
    ArrayList<String> dataList;
    int  clickPosition= -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        cityList = findViewById(R.id.city_list);
        addButton = findViewById(R.id.add_button);
        deleteButton = findViewById(R.id.delete_button);
        confirmButton = findViewById(R.id.confirm_button);
        addCityEditText = findViewById(R.id.add_city_field);
        String []cities = {"Edmonton", "Vancouver", "Moscow"};

        addCityEditText.setVisibility(View.INVISIBLE);
        confirmButton.setVisibility(View.INVISIBLE);
        dataList = new ArrayList<>();
        dataList.addAll(Arrays.asList(cities));
        cityAdapter = new ArrayAdapter<>( this, R.layout.content, dataList);
        cityList.setAdapter(cityAdapter);
        addButton.setOnClickListener(v -> {
            addCityEditText.setVisibility(View.VISIBLE);
            confirmButton.setVisibility(View.VISIBLE);
        });
        confirmButton.setOnClickListener(v -> {
            String newCity = addCityEditText.getText().toString();
            if (!newCity.isEmpty()) {
                dataList.add(newCity);
                cityAdapter.notifyDataSetChanged();
                addCityEditText.setText(""); // Clear the input
            }
        });
        deleteButton.setOnClickListener(v -> {
            String newCity = addCityEditText.getText().toString();
            if (clickPosition !=-1)
                dataList.remove(clickPosition);
            cityAdapter.notifyDataSetChanged();
        });
        cityList.setOnItemClickListener((parent, view, position, id) -> {
            clickPosition = position;
        });
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

    }
}