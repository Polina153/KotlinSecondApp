package com.example.kotlinsecondapp

import android.annotation.SuppressLint
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.kotlinsecondapp.github.GitHubApi
import com.example.kotlinsecondapp.github.User
import com.example.kotlinsecondapp.github.UserAdapter
import com.example.kotlinsecondapp.rickandmorty.CharacterAdapter
import com.example.kotlinsecondapp.rickandmorty.CharactersResponse
import com.example.kotlinsecondapp.rickandmorty.RickAndMortyApi
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity : AppCompatActivity() {
    private lateinit var recyclerView: RecyclerView
    //private lateinit var adapter: UserAdapter
    private lateinit var adapter: CharacterAdapter


    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.usersRecyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        //fetchUsers()
        fetchCharacters()
    }

        private fun fetchCharacters() {
            val logging = HttpLoggingInterceptor().apply {
                level = HttpLoggingInterceptor.Level.BASIC
            }
            val client = OkHttpClient.Builder()
                .addInterceptor(logging)
                .build()

            val retrofit = Retrofit.Builder()
                .baseUrl("https://rickandmortyapi.com/api/")
                .client(client)
                .addConverterFactory(GsonConverterFactory.create())
                .build()

            val api = retrofit.create(RickAndMortyApi::class.java)

            api.getCharacters().enqueue(object : Callback<CharactersResponse> {

                override fun onResponse(
                    call: Call<CharactersResponse>,
                    response: Response<CharactersResponse>
                ) {
                    if (response.isSuccessful && response.body() != null) {
                        val characters = response.body()!!.results
                        adapter = CharacterAdapter(characters)
                        recyclerView.adapter = adapter
                    } else {
                        Toast.makeText(
                            this@MainActivity,
                            "Ошибка загрузки данных",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }

                override fun onFailure(call: Call<CharactersResponse>, t: Throwable) {
                    Toast.makeText(
                        this@MainActivity,
                        "Ошибка соединения: ${t.message}",
                        Toast.LENGTH_SHORT
                    ).show()
                    Log.e("MainActivity", "Failure: ", t)
                }
            })
        }

/*    private fun fetchUsers() {
        val logging = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BASIC
        }
        val client = OkHttpClient.Builder()
            .addInterceptor(logging)
            .build()

        val retrofit = Retrofit.Builder()
            .baseUrl("https://api.github.com/")
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val api = retrofit.create(GitHubApi::class.java)

        api.getUsers().enqueue(object : Callback<List<User>> {
            override fun onResponse(call: Call<List<User>>, response: Response<List<User>>) {
                if (response.isSuccessful && response.body() != null) {
                    val users = response.body()!!
                    adapter = UserAdapter(users)
                    recyclerView.adapter = adapter
                } else {
                    Toast.makeText(this@MainActivity, "Ошибка загрузки данных", Toast.LENGTH_SHORT)
                        .show()
                }
            }


            override fun onFailure(call: Call<List<User>>, t: Throwable) {
                Toast.makeText(
                    this@MainActivity,
                    "Ошибка соединения: ${t.message}",
                    Toast.LENGTH_SHORT
                ).show()
                Log.e("MainActivity", "Failure: ", t)
            }

        })
    }*/
}
