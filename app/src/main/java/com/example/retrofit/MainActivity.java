package com.example.retrofit;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.retrofit.adapter.PhotoAdapter;
import com.example.retrofit.model.Photo;
import com.example.retrofit.network.ApiService;
import com.example.retrofit.network.RetrofitClient;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerViewPhotos;
    private PhotoAdapter photoAdapter;
    private static final String TAG = "MainActivity";

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerViewPhotos = findViewById(R.id.recyclerViewPhotos);
        recyclerViewPhotos.setLayoutManager(new LinearLayoutManager(this));

        photoAdapter = new PhotoAdapter(this, new ArrayList<Photo>());
        recyclerViewPhotos.setAdapter(photoAdapter);

        fetchPhotos();
    }

    private void fetchPhotos() {
        Toast.makeText(this, "Fetching photos...", Toast.LENGTH_SHORT).show();

        ApiService apiService = RetrofitClient.getClient().create(ApiService.class);
        Call<List<Photo>> call = apiService.getPhotos();

        call.enqueue(new Callback<List<Photo>>() {
            @Override
            public void onResponse(Call<List<Photo>> call, Response<List<Photo>> response) {
                Log.d(TAG, "onResponse called");

                if (response.isSuccessful() && response.body() != null) {
                    List<Photo> photos = response.body();
                    Log.d(TAG, "Got " + photos.size() + " photos from API");

                    if (photos.size() > 50) {
                        photos = photos.subList(0, 50);
                    }

                    Toast.makeText(MainActivity.this,
                            "Loaded " + photos.size() + " items",
                            Toast.LENGTH_SHORT).show();

                    photoAdapter.setPhotoList(photos);
                } else {
                    Toast.makeText(MainActivity.this,
                            "Response error: " + response.code(),
                            Toast.LENGTH_LONG).show();
                    Log.e(TAG, "Response not successful: " + response.code());
                }
            }

            @Override
            public void onFailure(Call<List<Photo>> call, Throwable t) {
                Toast.makeText(MainActivity.this,
                        "Network error: " + t.getMessage(),
                        Toast.LENGTH_LONG).show();
                Log.e(TAG, "onFailure: ", t);
            }
        });
    }
}
