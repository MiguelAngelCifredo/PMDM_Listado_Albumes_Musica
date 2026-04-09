package dam.pmdm.listadoalbummusica.ui;

import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import dam.pmdm.listadoalbummusica.R;
import dam.pmdm.listadoalbummusica.model.Song;

public class VideoclipActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_videoclip);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Song song = null;

        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            song = (Song) extras.getSerializable("song");
        } else {
            finish();
        }
        
        TextView txtSongTitle = findViewById(R.id.txtSongTitle);
        txtSongTitle.setText(song.getTitle());
        
        TextView txtLyric = findViewById(R.id.txtLyric);
        txtLyric.setText(song.getLyrics());

        WebView webVideoclip = findViewById(R.id.webVideoclip);
        webVideoclip.setWebViewClient(new WebViewClient());
        webVideoclip.getSettings().setJavaScriptEnabled(true);
        webVideoclip.loadUrl(song.getYoutubeUrl());

    }
}