package com.example.listazakupow4gr1;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private ListView listView;
    private ArrayList<String> listaProduktow;
    private ArrayAdapter<String> adapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        listaProduktow = new ArrayList<>();
        //testowo
        listaProduktow.add("mleko");
        listaProduktow.add("sok");
        listaProduktow.add("woda");
        adapter = new ArrayAdapter<>(MainActivity.this, android.R.layout.simple_list_item_1,listaProduktow);
        listView = findViewById(R.id.listViewProdukt);
        listView.setAdapter(adapter);
    }
}