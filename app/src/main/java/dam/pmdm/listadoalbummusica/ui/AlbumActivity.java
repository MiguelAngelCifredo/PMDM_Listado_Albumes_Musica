package dam.pmdm.listadoalbummusica.ui;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.List;

import dam.pmdm.listadoalbummusica.R;
import dam.pmdm.listadoalbummusica.model.Album;

public class AlbumActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_album);
        getWindow().setStatusBarColor(getResources().getColor(R.color.black, getTheme()));

        // Cargar los álbumes desde el archivo JSON
        List<Album> lstAlbums = loadAlbumsFromJson(this);

        RecyclerView rvAlbums = findViewById(R.id.rvAlbums);
        RecyclerView.LayoutManager disposicion = (getResources().getConfiguration().orientation == Configuration.ORIENTATION_PORTRAIT)
                ? new LinearLayoutManager(this)
                : new GridLayoutManager(this, 2);
        rvAlbums.setLayoutManager(disposicion);
        AdaptadorAlbum adaptadorAlbum= new AdaptadorAlbum(lstAlbums);
        rvAlbums.setAdapter(adaptadorAlbum);
    }

    private static List<Album> loadAlbumsFromJson(Context context) {
        List<Album> albums = null;
        try (InputStream inputStream = context.getResources().openRawResource(R.raw.albums);
             Reader reader = new InputStreamReader(inputStream)
        ) {
            albums = new Gson().fromJson(reader, new TypeToken<List<Album>>() { }.getType());
        } catch (Exception e) {
            Log.e("ERROR JSON. ", e.getMessage());
        }
        return albums;
    }

}