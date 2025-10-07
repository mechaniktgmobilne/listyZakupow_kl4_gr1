package com.example.listazakupow4gr1;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private ListView listView;
    private ArrayList<String> listaProduktow;
    private ArrayAdapter<String> adapter;
    private Button buttonDodaj;
    private EditText editTextProdukt;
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
        buttonDodaj = findViewById(R.id.button);
        editTextProdukt = findViewById(R.id.editTextTextPersonName);
        buttonDodaj.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        String produkt = editTextProdukt.getText().toString();
                        listaProduktow.add(produkt);
                        adapter.notifyDataSetChanged();
                    }
                }
        );
        listView.setOnItemClickListener(
                new AdapterView.OnItemClickListener() {
                    @Override
                    public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                        //i zawiera indeks elementu z listy
                        listaProduktow.remove(i);
                        adapter.notifyDataSetChanged();
                    }
                }
        );
    }
}