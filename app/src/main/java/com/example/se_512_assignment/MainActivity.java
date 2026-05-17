package com.example.se_512_assignment;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.se_512_assignment.Adapters.CityAdapter;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    RecyclerView recyclerView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        recyclerView = findViewById(R.id.recyclerView);
        ArrayList<CityModel> list = new ArrayList<>();
        list.add(new CityModel(R.drawable.faisalabad, "Faisalabad", "The Manchester of Pakistan"));
        list.add(new CityModel(R.drawable.lahore, "Lahore", "The Heart of Punjab"));
        list.add(new CityModel(R.drawable.islamabad, "Islamabad", "The Beautiful Capital"));
        list.add(new CityModel(R.drawable.karachi, "Karachi", "The City of Lights"));
        list.add(new CityModel(R.drawable.multan, "Multan", "The City of Saints"));

        LinearLayoutManager layoutManager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(layoutManager);
        CityAdapter adapter = new CityAdapter(list, this);
        recyclerView.setAdapter(adapter);

        EdgeToEdge.enable(this);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}