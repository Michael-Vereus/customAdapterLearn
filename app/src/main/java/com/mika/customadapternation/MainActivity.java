package com.mika.customadapternation;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.mika.customadapternation.adapter.NationAdapter;

public class MainActivity extends AppCompatActivity {

    ListView listView;
    String[] nationName = {"Belgium", "Germany", "Monaco", "Luxemburg", "People's Republic of China"};
    int[] nationFlag = {R.drawable.belgium_flag, R.drawable.germany_flag, R.drawable.monaco_flag, R.drawable.luxemburg_flag, R.drawable.prc_flag};

    @SuppressLint("MissingInflatedId")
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
        listView = findViewById(R.id.listNation);
        NationAdapter nationAdapter = new NationAdapter(MainActivity.this, nationName, nationFlag);
        listView.setAdapter(nationAdapter);
    }
}