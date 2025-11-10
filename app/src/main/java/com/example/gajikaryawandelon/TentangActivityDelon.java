package com.example.gajikaryawandelon;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class TentangActivityDelon extends AppCompatActivity {
    private static final String TAG = "DelonDebug";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tentang_delon);

        Button btnKembali = findViewById(R.id.btn_kembali_tentang_delon);
        if (btnKembali != null) btnKembali.setOnClickListener(v -> finish());
        else Log.e(TAG, "btn_kembali_tentang_delon == null");
    }
}
