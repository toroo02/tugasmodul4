package com.example.tugasmodul4;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ShareCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements
        View.OnClickListener {
    EditText phoneNumber;
    EditText websiteUri;
    EditText locationUri;
    EditText textShare;
    Button buttonWebsite;
    Button buttonLocation;
    Button buttonText;
    Button buttonphone;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        phoneNumber = findViewById(R.id.edtPhoneNumber);
        websiteUri = findViewById(R.id.edtWebsiteUri);
        locationUri = findViewById(R.id.edtLocationUri);
        textShare = findViewById(R.id.edtShareText);
        buttonphone = findViewById(R.id.btnPhoneNumber);
        buttonphone.setOnClickListener(this);
        buttonWebsite = findViewById(R.id.btnWebsiteUri);
        buttonWebsite.setOnClickListener(this);
        buttonLocation = findViewById(R.id.btnLocationUri);
        buttonLocation.setOnClickListener(this);
        buttonText = findViewById(R.id.btnShareText);
        buttonText.setOnClickListener(this);
    }
    public void openDialPhone(View view) {
        String nomerTelepon = phoneNumber.getText().toString();

        if (nomerTelepon.isEmpty()) {
            Toast.makeText(this, "Masukkan Nomor Handphone terlebih dahulu", Toast.LENGTH_SHORT).show();
        } else {
            Intent dialPhone = new Intent(Intent.ACTION_DIAL,
                    Uri.parse("tel:" + nomerTelepon));
            startActivity(dialPhone);
        }
    }

    @Override
    public void onClick(View view) {
        int id = view.getId();

        if (id == R.id.btnWebsiteUri) {
            String url = websiteUri.getText().toString();

            if (url.isEmpty()) {
                Toast.makeText(this, "Masukkan Url terlebih dahulu", Toast.LENGTH_SHORT).show();
            } else {
                Intent openWebsite = new Intent(Intent.ACTION_VIEW,
                        Uri.parse(url));
                startActivity(openWebsite);
            }


        } else if (id == R.id.btnLocationUri) {
            String lokasi = locationUri.getText().toString();
            if (lokasi.isEmpty()) {
                Toast.makeText(this, "Masukkan Lokasi terlebih dahulu", Toast.LENGTH_SHORT).show();
            } else {
                Intent openLocation = new Intent(Intent.ACTION_VIEW,
                        Uri.parse("geo:0,0?q=" + lokasi));
                startActivity(openLocation);
            }


        } else if (id == R.id.btnShareText) {

            String teks = textShare.getText().toString();

            if (teks.isEmpty()) {
                Toast.makeText(this, "Masukkan Teks terlebih dahulu", Toast.LENGTH_SHORT).show();
            } else {
                ShareCompat.IntentBuilder
                        .from(this)
                        .setType("text/plan")
                        .setChooserTitle("Share this text with: ")
                        .setText(teks)
                        .startChooser();
            }
        }
    }
}