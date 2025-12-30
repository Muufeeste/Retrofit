package com.example.retrofit

import android.os.Bundle
import android.util.Log
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.LiveData
import androidx.lifecycle.Observer
import androidx.lifecycle.liveData

import retrofit2.Response


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
         val textview: TextView = findViewById(R.id.textView)
        //This variable creates an instance of the AlbumService using Retrofit.
        val retrofitService = RetrofitInstance
            .getRetrofitInstance()
            .create(AlbumService::class.java)
        //This variable uses LiveData to asynchronously fetch album data from the server.
        //emit function is used to emit the response received from the getAlbums() method of the AlbumService.

        val responseLiveData : LiveData<Response<Albums>> =
            liveData {
               /* val response = retrofitService.getAlbums()
                emit(response)*/
                val resonpse2 = retrofitService.getSpecificAlbums(6)
                emit(resonpse2)
            }
        //This observer listens for changes in the responseLiveData and processes the received album data.
        responseLiveData.observe(this, Observer {
            val albumsList = it.body()?.listIterator()
            if (albumsList != null) {
                while (albumsList.hasNext()){
                    val albumsItem = albumsList.next()
                    Log.i("TAGY", albumsItem.title)
                    val result = " " + "Album Title : ${albumsItem.title}\n"
                    textview.append(result)

                }
            }
        })
    }

    }