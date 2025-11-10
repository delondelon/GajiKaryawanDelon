package com.example.gajikaryawandelon;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivityDelon extends AppCompatActivity {

    ImageButton btnGaji, btnPetunjuk, btnTentang, btnExit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_delon);

        btnGaji = findViewById(R.id.btn_gaji_delon);
        btnPetunjuk = findViewById(R.id.btn_petunjuk_delon);
        btnTentang = findViewById(R.id.btn_tentang_delon);
        btnExit = findViewById(R.id.btn_exit_delon);

        btnGaji.setOnClickListener(v -> startActivity(new Intent(this, GajiActivityDelon.class)));
        btnPetunjuk.setOnClickListener(v -> startActivity(new Intent(this, PetunjukActivityDelon.class)));
        btnTentang.setOnClickListener(v -> startActivity(new Intent(this, TentangActivityDelon.class)));
        btnExit.setOnClickListener(v -> finishAffinity());
    }
}
