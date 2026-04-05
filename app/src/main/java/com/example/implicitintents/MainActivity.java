package com.example.implicitintents;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText editUrl, editLocation, editTextShare;
    Button btnWeb, btnMap, btnShare;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editUrl = findViewById(R.id.editUrl);
        editLocation = findViewById(R.id.editLocation);
        editTextShare = findViewById(R.id.editTextShare);

        btnWeb = findViewById(R.id.btnWeb);
        btnMap = findViewById(R.id.btnMap);
        btnShare = findViewById(R.id.btnShare);

        // Ouvrir site dans navigateur externe
        btnWeb.setOnClickListener(v -> {
            String url = editUrl.getText().toString().trim();

            if (url.isEmpty()) {
                editUrl.setError("Entrer une URL");
                return;
            }

            if (!url.startsWith("http://") && !url.startsWith("https://")) {
                url = "https://" + url;
            }

            Uri uri = Uri.parse(url);
            Intent intent = new Intent(Intent.ACTION_VIEW, uri);

            startActivity(intent);
        });

        //  Ouvrir map
        btnMap.setOnClickListener(v -> {
            String location = editLocation.getText().toString().trim();

            if (location.isEmpty()) {
                editLocation.setError("Entrer un lieu");
                return;
            }

            Uri geoUri = Uri.parse("geo:0,0?q=" + Uri.encode(location));
            Intent intent = new Intent(Intent.ACTION_VIEW, geoUri);

            startActivity(intent);
        });

        //  Partager texte
        btnShare.setOnClickListener(v -> {
            String text = editTextShare.getText().toString().trim();

            if (text.isEmpty()) {
                editTextShare.setError("Entrer un texte");
                return;
            }

            Intent intent = new Intent(Intent.ACTION_SEND);
            intent.setType("text/plain");
            intent.putExtra(Intent.EXTRA_TEXT, text);

            startActivity(Intent.createChooser(intent, "Partager via"));
        });
    }
}




