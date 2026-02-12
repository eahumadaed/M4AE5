package com.lagserv.M4_AE501;

import android.os.Bundle;
import android.util.Log;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class WebViewActivity extends AppCompatActivity {

    private static final String TAG = "WebViewActivity";
    private WebView webView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_webview);

        webView = findViewById(R.id.webView);

        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);

        webView.setWebViewClient(new WebViewClient());

        String address = getIntent().getStringExtra("address");
        if (address == null || address.trim().isEmpty()) {
            Toast.makeText(this, "Dirección inválida", Toast.LENGTH_SHORT).show();
            address = "about:blank";
        }

        Log.i(TAG, "Loading url=" + address);
        webView.loadUrl(address);
    }

    @Override
    public void onBackPressed() {
        if (webView != null && webView.canGoBack()) {
            webView.goBack();
            return;
        }
        Toast.makeText(this, "No se puede volver en esta pantalla", Toast.LENGTH_SHORT).show();
    }
}