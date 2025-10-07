package com.example.listazakupow4gr1;

import androidx.appcompat.app.AppCompatActivity;

import android.graphics.Color;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private ListView listView;
    private ArrayList<Produkt> listaProduktow;
    private ArrayAdapter<Produkt> adapter;
    private Button buttonDodaj;
    private EditText editTextProdukt;
    private EditText editTextCena;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        listaProduktow = new ArrayList<>();
        //testowo
        listaProduktow.add(new Produkt("mleko",3.5));
        listaProduktow.add(new Produkt("sok",5.3));
        listaProduktow.add(new Produkt("woda",4.2));
        adapter = new ArrayAdapter<>(MainActivity.this, android.R.layout.simple_list_item_1,listaProduktow);
        listView = findViewById(R.id.listViewProdukt);
        listView.setAdapter(adapter);
        buttonDodaj = findViewById(R.id.button);
        editTextProdukt = findViewById(R.id.editTextTextPersonName);
        editTextCena = findViewById(R.id.editTextNumberDecimal);
        buttonDodaj.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        String produkt = editTextProdukt.getText().toString();
                      double cena = Double.parseDouble(editTextCena.getText().toString());

                       listaProduktow.add(new Produkt(produkt,cena));
                        adapter.notifyDataSetChanged();
                    }
                }
        );
        listView.setOnItemClickListener(
                new AdapterView.OnItemClickListener() {
                    @Override
                    public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                        //i zawiera indeks elementu z listy
                       // listaProduktow.remove(i);
                        if(listaProduktow.get(i).isCzySkreslone()){
                            listaProduktow.get(i).setCzySkreslone(false);
                        }
                        else{
                            listaProduktow.get(i).setCzySkreslone(true);
                        }
                        view.setBackgroundColor(Color.GREEN);
                        TextView textView = (TextView)view;
                        if(textView.getPaintFlags() == Paint.STRIKE_THRU_TEXT_FLAG){
                            textView.setPaintFlags(Paint.ANTI_ALIAS_FLAG);

                        }
                        else{
                            textView.setPaintFlags(Paint.STRIKE_THRU_TEXT_FLAG);
                        }
                        adapter.notifyDataSetChanged();
                    }
                }
        );
    }
}