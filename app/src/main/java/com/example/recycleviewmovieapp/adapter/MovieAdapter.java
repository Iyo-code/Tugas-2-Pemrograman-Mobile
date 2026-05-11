package com.example.recycleviewmovieapp.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.recycleviewmovieapp.DetailActivity;


import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions;
import com.example.recycleviewmovieapp.R;
import com.example.recycleviewmovieapp.model.Movie;

import java.util.List;

public class MovieAdapter extends RecyclerView.Adapter<MovieAdapter.MovieViewHolder> {

    private Context context;
    private List<Movie> movieList;

    public MovieAdapter(Context context, List<Movie> movieList) {
        this.context = context;
        this.movieList = movieList;
    }

    @NonNull
    @Override
    public MovieViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_movie, parent, false);
        return new MovieViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MovieViewHolder holder, int position) {
        Movie movie = movieList.get(position);

        holder.tvTitle.setText(movie.getTitle());
        String overview = movie.getOverview() != null && !movie.getOverview().isEmpty()
                ? movie.getOverview()
                : "Sinopsis tidak tersedia.";
        holder.tvOverview.setText(overview);
        holder.tvRating.setText("⭐ " + String.format("%.1f", movie.getVoteAverage()));

        String year = movie.getReleaseDate() != null && movie.getReleaseDate().length() >= 4
                ? movie.getReleaseDate().substring(0, 4) : "-";
        holder.tvYear.setText("📅 " + year);

        String imageUrl = "https://image.tmdb.org/t/p/w342" + movie.getPosterPath();
        Glide.with(context)
                .load(imageUrl)
                .placeholder(R.drawable.ic_launcher_background)
                .diskCacheStrategy(DiskCacheStrategy.ALL)
                .transition(DrawableTransitionOptions.withCrossFade())
                .into(holder.imgPoster);
        holder.itemView.setOnClickListener(v -> {
            android.content.Intent intent = new android.content.Intent(context, DetailActivity.class);
            intent.putExtra("title",      movie.getTitle());
            intent.putExtra("overview",   movie.getOverview());
            intent.putExtra("posterPath", movie.getPosterPath());
            intent.putExtra("releaseDate",movie.getReleaseDate());
            intent.putExtra("rating",     movie.getVoteAverage());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return movieList.size();
    }

    public static class MovieViewHolder extends RecyclerView.ViewHolder {
        ImageView imgPoster;
        TextView tvTitle, tvOverview, tvRating, tvYear;

        public MovieViewHolder(@NonNull View itemView) {
            super(itemView);
            imgPoster   = itemView.findViewById(R.id.imgPoster);
            tvTitle     = itemView.findViewById(R.id.tvTitle);
            tvOverview  = itemView.findViewById(R.id.tvOverview);
            tvRating    = itemView.findViewById(R.id.tvRating);
            tvYear      = itemView.findViewById(R.id.tvYear);
        }
    }
}