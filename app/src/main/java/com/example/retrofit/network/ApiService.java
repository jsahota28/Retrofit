package com.example.retrofit.network;

import com.example.retrofit.model.Photo;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;

public interface ApiService {

    @GET("/photos")
    Call<List<Photo>> getPhotos();
}
