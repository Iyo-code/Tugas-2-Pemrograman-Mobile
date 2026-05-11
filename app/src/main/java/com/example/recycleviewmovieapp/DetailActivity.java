package com.example.recycleviewmovieapp;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;

public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        ImageView imgPoster   = findViewById(R.id.imgPosterDetail);
        TextView tvTitle      = findViewById(R.id.tvTitleDetail);
        TextView tvRating     = findViewById(R.id.tvRatingDetail);
        TextView tvYear       = findViewById(R.id.tvYearDetail);
        TextView tvOverview   = findViewById(R.id.tvOverviewDetail);

        // Ambil data dari intent
        String title      = getIntent().getStringExtra("title");
        String overview   = getIntent().getStringExtra("overview");
        String posterPath = getIntent().getStringExtra("posterPath");
        String releaseDate= getIntent().getStringExtra("releaseDate");
        double rating     = getIntent().getDoubleExtra("rating", 0);

        tvTitle.setText(title);
        String overviewText = overview != null && !overview.isEmpty()
                ? overview
                : "Sinopsis tidak tersedia.";
        tvOverview.setText(overviewText);
        tvRating.setText("⭐ " + String.format("%.1f", rating) + " / 10");

        String year = releaseDate != null && releaseDate.length() >= 4
                ? releaseDate.substring(0, 4) : "-";
        tvYear.setText("📅 " + year);

        String imageUrl = "https://image.tmdb.org/t/p/w500" + posterPath;
        Glide.with(this)
                .load(imageUrl)
                .diskCacheStrategy(DiskCacheStrategy.ALL)
                .into(imgPoster);

        // Tombol back
        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
    }
}