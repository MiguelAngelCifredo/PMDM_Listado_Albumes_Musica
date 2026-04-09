package dam.pmdm.listadoalbummusica.ui;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

import androidx.appcompat.app.AppCompatActivity;

import dam.pmdm.listadoalbummusica.R;

@SuppressWarnings("CustomSplashScreen")
public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);
        getWindow().setStatusBarColor(getResources().getColor(R.color.black, getTheme()));

        new Handler().postDelayed(() -> {
            Intent intent = new Intent(this, AlbumActivity.class);
            startActivity(intent);
            finish();
        }, 2000);
    }
}