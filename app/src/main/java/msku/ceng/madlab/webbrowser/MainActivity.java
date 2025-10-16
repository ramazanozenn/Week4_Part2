package msku.ceng.madlab.webbrowser;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private WebView webView;
    private EditText txtAddress;
    private Button btnGo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Pencere kenar ayarları
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // UI bileşenlerini başlatma (XML ID'leri ile eşleştirme)
        webView = findViewById(R.id.webview);
        txtAddress = findViewById(R.id.address);
        btnGo = findViewById(R.id.go);

        // WebView ayarları
        webView.setWebViewClient(new WebViewClient());
        // Web içeriğinin sorunsuz yüklenmesi için JavaScript'i etkinleştirebilirsiniz
        // webView.getSettings().setJavaScriptEnabled(true);

        // 1. BUTON TIKLAMA İŞLEMİ (Kullanıcının adrese gitme isteği)
        btnGo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) { // onClick metodu burada doğru şekilde tanımlandı
                String url = txtAddress.getText().toString();

                if (!url.startsWith("http://") && !url.startsWith("https://")) {
                    url = "http://" + url;
                }

                webView.loadUrl(url);
            }
        }); // Listener burada kapanır

        // 2. HARİCİ INTENT KONTROLÜ (Başka uygulamadan URL ile çağrılma)
        Intent intent = getIntent();
        Uri data = intent.getData();

        if (Intent.ACTION_VIEW.equals(intent.getAction()) && data != null) {
            String url = data.toString();

            webView.loadUrl(url);
            txtAddress.setText(url);
        }

    } // onCreate metodu burada kapanır.

    // --- Menü Oluşturma Metodu ---
    @Override
    public boolean onCreateOptionsMenu(Menu menu){
        MenuInflater inflater = getMenuInflater();
        // R.menu.menu dosyanızın var olduğunu varsayarız
        inflater.inflate(R.menu.menu, menu);
        return true; // Menünün görünmesi için 'true' dönülmelidir.
        // return super.onCreateOptionsMenu(menu); yerine 'return true;' daha yaygındır
    }
}