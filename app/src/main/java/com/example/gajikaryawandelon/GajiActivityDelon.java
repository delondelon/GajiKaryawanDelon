package com.example.gajikaryawandelon;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.text.NumberFormat;
import java.util.Locale;

public class GajiActivityDelon extends AppCompatActivity {
    EditText etNIK, etNama, etGajiPokok, etTunjanganJabatan, etJumlahHari;
    Button btnHitung;
    TextView tvTunjanganMakan, tvTunjanganTransport, tvGajiKotor, tvGajiBersih;

    private boolean isEditing = false; // untuk hindari loop TextWatcher

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gaji_delon);

        etNIK = findViewById(R.id.et_nik_delon);
        etNama = findViewById(R.id.et_nama_delon);
        etGajiPokok = findViewById(R.id.et_gajipokok_delon);
        etTunjanganJabatan = findViewById(R.id.et_tunjanganjabatan_delon);
        etJumlahHari = findViewById(R.id.et_jumlahhari_delon);

        btnHitung = findViewById(R.id.btn_hitung_delon);

        tvTunjanganMakan = findViewById(R.id.tv_tunjangan_makan_delon);
        tvTunjanganTransport = findViewById(R.id.tv_tunjangan_transport_delon);
        tvGajiKotor = findViewById(R.id.tv_gaji_kotor_delon);
        tvGajiBersih = findViewById(R.id.tv_gaji_bersih_delon);

        // Tambahkan formatter rupiah ke field yang diperlukan
        addRupiahFormatter(etGajiPokok);
        addRupiahFormatter(etTunjanganJabatan);

        btnHitung.setOnClickListener(v -> hitungGaji());
    }

    private void addRupiahFormatter(EditText editText) {
        editText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public void afterTextChanged(Editable s) {
                if (isEditing) return;

                isEditing = true;
                String cleanString = s.toString().replaceAll("[Rp,.\\s]", "");

                if (!cleanString.isEmpty()) {
                    double parsed = Double.parseDouble(cleanString);
                    String formatted = formatRupiah(parsed);
                    editText.setText(formatted);
                    editText.setSelection(formatted.length());
                }

                isEditing = false;
            }
        });
    }

    private void hitungGaji() {
        if (TextUtils.isEmpty(etGajiPokok.getText()) ||
                TextUtils.isEmpty(etTunjanganJabatan.getText()) ||
                TextUtils.isEmpty(etJumlahHari.getText())) {
            Toast.makeText(this, "Isi semua data terlebih dahulu.", Toast.LENGTH_LONG).show();
            return;
        }

        try {
            double gajiPokok = parseRupiah(etGajiPokok.getText().toString());
            double tunjanganJabatan = parseRupiah(etTunjanganJabatan.getText().toString());
            int jumlahHari = Integer.parseInt(etJumlahHari.getText().toString());

            double tunjanganMakan = jumlahHari * 10000.0;
            double tunjanganTransport = jumlahHari * 5000.0;
            double gajiKotor = gajiPokok + tunjanganJabatan + tunjanganMakan + tunjanganTransport;
            double pajak = 0.10 * gajiKotor;
            double gajiBersih = gajiKotor - pajak;

            tvTunjanganMakan.setText("Tunjangan Makan: " + formatRupiah(tunjanganMakan));
            tvTunjanganTransport.setText("Tunjangan Transport: " + formatRupiah(tunjanganTransport));
            tvGajiKotor.setText("Gaji Kotor: " + formatRupiah(gajiKotor));
            tvGajiBersih.setText("Gaji Bersih: " + formatRupiah(gajiBersih));

        } catch (Exception e) {
            Toast.makeText(this, "Input tidak valid.", Toast.LENGTH_LONG).show();
        }
    }

    private String formatRupiah(double number) {
        NumberFormat format = NumberFormat.getCurrencyInstance(new Locale("in", "ID"));
        return format.format(number).replace(",00", "");
    }

    private double parseRupiah(String value) {
        return Double.parseDouble(value.replaceAll("[^0-9]", ""));
    }
}
