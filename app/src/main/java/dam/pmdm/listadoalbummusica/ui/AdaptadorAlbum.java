package dam.pmdm.listadoalbummusica.ui;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import dam.pmdm.listadoalbummusica.R;
import dam.pmdm.listadoalbummusica.model.Album;

public class AdaptadorAlbum extends RecyclerView.Adapter<AdaptadorAlbum.HolderAlbum> {

    List<Album> dataSet;
    Context context;

    public AdaptadorAlbum(List<Album> lstAlbums) {
        dataSet = lstAlbums;
    }

    @NonNull
    @Override
    public HolderAlbum onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        context = parent.getContext();
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_album, parent, false);
        return new HolderAlbum(view);
    }

    @Override
    public void onBindViewHolder(@NonNull HolderAlbum holder, int position) {
        Album item = dataSet.get(position);

        holder.item_album.setOnClickListener(v-> {
            Intent intent = new Intent(context, SongsActivity.class);
            intent.putExtra("album", item);
            context.startActivity(intent);
        });

        holder.txtTitle.setText(item.getTitle());
        holder.txtReleaseDate.setText("Año: " + item.getReleaseDate().substring(0, 4));
        holder.txtCopies.setText("Ventas: " + item.getCopiesSold() + " M");

        int resId = context.getResources().getIdentifier(item.getImageResourceName(), "drawable", context.getPackageName());
        holder.imgCover.setImageResource(resId);
    }

    @Override
    public int getItemCount() {
        return dataSet.size();
    }

    public class HolderAlbum extends RecyclerView.ViewHolder {
        ConstraintLayout item_album;
        TextView  txtTitle;
        TextView  txtReleaseDate;
        TextView  txtCopies;
        ImageView imgCover;

        public HolderAlbum(@NonNull View itemView) {
            super(itemView);
            item_album = itemView.findViewById(R.id.item_album);
            txtTitle = itemView.findViewById(R.id.txtTitle);
            txtReleaseDate = itemView.findViewById(R.id.txtReleaseDate);
            txtCopies = itemView.findViewById(R.id.txtCopies);
            imgCover = itemView.findViewById(R.id.imgCover);
        }

    }
}