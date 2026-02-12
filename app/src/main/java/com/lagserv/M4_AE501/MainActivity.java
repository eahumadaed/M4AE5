package com.lagserv.M4_AE501;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "MainActivity";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText etAddress = findViewById(R.id.etAddress);
        CheckBox cbConfirm = findViewById(R.id.cbConfirm);
        Button btnOpen = findViewById(R.id.btnOpen);

        btnOpen.setOnClickListener(v -> {
            Log.i(TAG, "Button clicked");

            String address = etAddress.getText().toString().trim();
            boolean checked = cbConfirm.isChecked();

            Log.i(TAG, "Checked=" + checked + ", address=" + address);

            if (address.isEmpty()) {
                Toast.makeText(this, "Ingresa una dirección", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!address.startsWith("http://") && !address.startsWith("https://")) {
                address = "https://" + address;
            }

            String estado = checked ? "marcada" : "desmarcada";
            Toast.makeText(this, "Checkbox: " + estado + " | Dirección: " + address, Toast.LENGTH_LONG).show();

            Log.i(TAG, "Opening WebViewActivity");
            Intent intent = new Intent(this, WebViewActivity.class);
            intent.putExtra("address", address);
            startActivity(intent);
        });
    }
}