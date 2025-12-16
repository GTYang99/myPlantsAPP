package com.example.myplantsapp;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    ListView listView;
    ArrayList<Planet> planetsArrayList;
    private PlanetAdapter planetAdapter;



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
        // 1) AdapterView: a ListView
        listView = findViewById(R.id.listView);

        // 2) Data Source: ArrayList<Planet>
        planetsArrayList = new ArrayList<>();

        Planet planetMercury = new Planet("Mercury", "0", R.drawable.mercury);
        Planet planetEarth = new Planet("Earth", "1", R.drawable.earth);
        Planet planetVenus = new Planet("Venus", "2", R.drawable.venus);
        Planet planetMars = new Planet("Mars", "3", R.drawable.mars);
        Planet planetJupiter = new Planet("Jupiter", "4", R.drawable.jupiter);
        Planet planetSaturn = new Planet("Saturn", "5", R.drawable.saturn);
        Planet planetUranus = new Planet("Uranus", "6", R.drawable.uranus);
        Planet planetNeptune = new Planet("Neptune", "7", R.drawable.neptune);
        Planet planetPluto = new Planet("Pluto", "8", R.drawable.pluto);

        planetsArrayList.add(planetMercury);
        planetsArrayList.add(planetVenus);
        planetsArrayList.add(planetMars);
        planetsArrayList.add(planetJupiter);
        planetsArrayList.add(planetSaturn);
        planetsArrayList.add(planetUranus);
        planetsArrayList.add(planetNeptune);
        planetsArrayList.add(planetPluto);
        planetsArrayList.add(planetEarth);

        // Adapter
        planetAdapter = new PlanetAdapter(planetsArrayList, getApplicationContext());
        listView.setAdapter(planetAdapter);

        // Handling Click Events
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                Toast.makeText(MainActivity.this,
                        "Planet: " + planetAdapter.getItem(i).getPlanetName(),
                        Toast.LENGTH_SHORT).show();
            }
        });

    }
}
