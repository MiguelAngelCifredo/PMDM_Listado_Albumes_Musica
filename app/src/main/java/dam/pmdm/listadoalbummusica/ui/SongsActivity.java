package dam.pmdm.listadoalbummusica.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

import dam.pmdm.listadoalbummusica.R;
import dam.pmdm.listadoalbummusica.model.Album;
import dam.pmdm.listadoalbummusica.model.Song;

public class SongsActivity extends AppCompatActivity {

    Album album;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_songs);
        getWindow().setStatusBarColor(getResources().getColor(R.color.black, getTheme()));

        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            album = (Album) extras.getSerializable("album");
        } else {
            finish();
        }

        ImageView imgDetCover = findViewById(R.id.imgDetCover);
        TextView txtDetTitle = findViewById(R.id.txtDetTitle);
        TextView txtDetReleaseDate = findViewById(R.id.txtDetReleaseDate);
        ListView lvSongs = findViewById(R.id.lvSongs);

        // Requiere API 34: List<String> songsName = album.getSongs().stream().map(Song::getTitle).toList();
        List<String> songsName = new ArrayList<>();
        for (Song song : album.getSongs()) {
            songsName.add(song.getTitle());
        }


        int resId = getResources().getIdentifier(album.getImageResourceName(), "drawable", getPackageName());
        imgDetCover.setImageResource(resId);
        txtDetTitle.setText(album.getTitle());
        txtDetReleaseDate.setText(album.getReleaseDate());

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, songsName);
        lvSongs.setAdapter(adapter);
        lvSongs.setOnItemClickListener((parent, v, position, id) -> {
            Intent intent = new Intent(this, VideoclipActivity.class);
            intent.putExtra("song", album.getSongs().get(position));
            startActivity(intent);
        });

    }
}