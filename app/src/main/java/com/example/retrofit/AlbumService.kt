package com.example.retrofit
import retrofit2.http.GET
import retrofit2.Response
import retrofit2.http.Query

//This interface defines the Retrofit service for fetching album data from a remote server.
interface AlbumService {
    //You should specify the endpoint for fetching albums.
    @GET("/albums")
    suspend fun getAlbums(): Response<Albums>
    @GET("/albums")
    suspend fun getSpecificAlbums(@Query("userId") userId: Int): Response<Albums>


}