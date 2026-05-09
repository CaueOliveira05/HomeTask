package com.example.hometask

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import okhttp3.ResponseBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class EditarUsuarioActivity : AppCompatActivity() {

    private lateinit var nomeEditText: EditText
    private lateinit var emailEditText: EditText
    private lateinit var senhaEditText: EditText
    private lateinit var salvarButton: Button

    private var usuarioId: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_editar_usuario)

        nomeEditText = findViewById(R.id.nomeEditText)
        emailEditText = findViewById(R.id.emailEditText)
        senhaEditText = findViewById(R.id.senhaEditText)
        salvarButton = findViewById(R.id.salvarButton)

        // Receber dados da Intent
        usuarioId = intent.getIntExtra("USUARIO_ID", 0)

        nomeEditText.setText(
            intent.getStringExtra("USUARIO_NOME")
        )

        emailEditText.setText(
            intent.getStringExtra("USUARIO_DESC")
        )

        senhaEditText.setText(
            intent.getStringExtra("USUARIO_PRECO")
        )


        val retrofit = Retrofit.Builder()
            .baseUrl("http://192.168.1.72/meu_projeto_api/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val apiService = retrofit.create(ApiService::class.java)

        salvarButton.setOnClickListener {

            Toast.makeText(
                this,
                "ID: $usuarioId",
                Toast.LENGTH_LONG
            ).show()

            apiService.editarUsuario(
                usuarioId,
                nomeEditText.text.toString(),
                emailEditText.text.toString(),
                senhaEditText.text.toString()

            ).enqueue(object : Callback<ResponseBody> {

                override fun onResponse(
                    call: Call<ResponseBody>,
                    response: Response<ResponseBody>
                ) {

                    Toast.makeText(
                        this@EditarUsuarioActivity,
                        "HTTP: ${response.code()}",
                        Toast.LENGTH_LONG
                    ).show()

                    if (response.isSuccessful) {

                        val resposta =
                            response.body()?.string()

                        Toast.makeText(
                            this@EditarUsuarioActivity,
                            resposta,
                            Toast.LENGTH_LONG
                        ).show()
                        finish()
                    } else {

                        Toast.makeText(
                            this@EditarUsuarioActivity,
                            "Erro na atualização",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                }

                override fun onFailure(
                    call: Call<ResponseBody>,
                    t: Throwable
                ) {

                    Toast.makeText(
                        this@EditarUsuarioActivity,
                        "Erro: ${t.message}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            })
        }
    }
}