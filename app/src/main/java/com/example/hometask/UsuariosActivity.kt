package com.example.hometask

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

class UsuariosActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: CustomAdapter
    private lateinit var incluirUsuarioButton: Button

    // API GLOBAL
    private lateinit var apiService: ApiService

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_usuarios)

        recyclerView =
            findViewById(R.id.recyclerViewUsuarios)

        recyclerView.layoutManager =
            LinearLayoutManager(this)

        incluirUsuarioButton =
            findViewById(R.id.incluirUsuarioButton)

        // LOGGING
        val logging =
            HttpLoggingInterceptor {

                    message ->

                Log.d("API", message)
            }

        logging.level =
            HttpLoggingInterceptor.Level.BODY

        // CLIENT
        val client = OkHttpClient.Builder()
            .addInterceptor(logging)
            .connectTimeout(
                30,
                TimeUnit.SECONDS
            )
            .readTimeout(
                30,
                TimeUnit.SECONDS
            )
            .writeTimeout(
                30,
                TimeUnit.SECONDS
            )
            .build()

        // RETROFIT
        val retrofit = Retrofit.Builder()
            .baseUrl(
                "http://192.168.1.72/meu_projeto_api/"
            )
            .client(client)
            .addConverterFactory(
                GsonConverterFactory.create()
            )
            .build()

        apiService =
            retrofit.create(ApiService::class.java)

        // CARREGAR LISTA
        carregarUsuarios()

        // BOTÃO INCLUIR
        incluirUsuarioButton.setOnClickListener {

            val intent = Intent(
                this,
                IncluirUsuarioActivity::class.java
            )

            startActivity(intent)
        }
    }

    // ATUALIZA AUTOMATICAMENTE
    override fun onResume() {

        super.onResume()

        carregarUsuarios()
    }

    // FUNÇÃO PARA BUSCAR UsuarioS
    private fun carregarUsuarios() {

        apiService.getUsuarios()
            .enqueue(object : Callback<List<Usuario>> {

                override fun onResponse(
                    call: Call<List<Usuario>>,
                    response: Response<List<Usuario>>
                ) {

                    if (response.isSuccessful) {

                        val Usuarios = response.body()?.toMutableList()
                            ?: mutableListOf()

                        Log.d(
                            "USUARIOS",
                            Usuarios.toString()
                        )

                        adapter = CustomAdapter(
                            Usuarios,
                            apiService
                        )

                        recyclerView.adapter =
                            adapter

                    } else {

                        Toast.makeText(
                            this@UsuariosActivity,
                            "Erro: ${response.code()}",
                            Toast.LENGTH_LONG
                        ).show()

                        Log.e(
                            "API_ERROR",
                            "Código: ${response.code()}"
                        )
                    }
                }

                override fun onFailure(
                    call: Call<List<Usuario>>,
                    t: Throwable
                ) {

                    Toast.makeText(
                        this@UsuariosActivity,
                        "Erro: ${t.message}",
                        Toast.LENGTH_LONG
                    ).show()

                    Log.e(
                        "API_FAILURE",
                        "Erro",
                        t
                    )
                }
            })
    }
}