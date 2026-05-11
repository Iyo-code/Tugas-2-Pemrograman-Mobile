package com.example.recycleviewmovieapp;

import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.recycleviewmovieapp.adapter.MovieAdapter;
import com.example.recycleviewmovieapp.api.RetrofitClient;
import com.example.recycleviewmovieapp.model.Movie;
import com.example.recycleviewmovieapp.model.MovieResponse;
import com.example.recycleviewmovieapp.api.ApiService;

import java.util.List;
import android.util.Log;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ProgressBar progressBar;
    private MovieAdapter adapter;

    private static final String API_KEY = "47857b2c408a899943cd456130ed50c1";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        progressBar  = findViewById(R.id.progressBar);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        fetchMovies();
    }

    private void fetchMovies() {
        progressBar.setVisibility(View.VISIBLE);

        RetrofitClient.getInstance()
                .getApiService()
                .getPopularMovies(API_KEY, "id-ID", 1)
                .enqueue(new Callback<MovieResponse>() {
                    @Override
                    public void onResponse(Call<MovieResponse> call, Response<MovieResponse> response) {
                        progressBar.setVisibility(View.GONE);
                        if (response.isSuccessful() && response.body() != null) {
                            List<Movie> movies = response.body().getResults();
                            Log.d("FILM", "Jumlah film: " + movies.size()); // tambahkan ini
                            adapter = new MovieAdapter(MainActivity.this, movies);
                            recyclerView.setAdapter(adapter);
                        } else {
                            Log.d("FILM", "Response gagal: " + response.code()); // tambahkan ini
                        }
                    }

                    @Override
                    public void onFailure(Call<MovieResponse> call, Throwable t) {
                        progressBar.setVisibility(View.GONE);
                        Log.e("FILM", "onFailure: " + t.getMessage()); // tambahkan ini
                        Toast.makeText(MainActivity.this,
                                "Gagal memuat data: " + t.getMessage(),
                                Toast.LENGTH_LONG).show();
                    }
                });
    }
}