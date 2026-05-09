package com.example.hometask

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import okhttp3.ResponseBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class CustomAdapter(
    private val dataSet: MutableList<Usuario>,
    private val apiService: ApiService
) : RecyclerView.Adapter<CustomAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {

        val nome: TextView =
            view.findViewById(R.id.nomeUsuario)

        val email: TextView =
            view.findViewById(R.id.emailUsuario)

        val senha: TextView =
            view.findViewById(R.id.senhaUsuario)

        val editarButton: Button =
            view.findViewById(R.id.editarButton)

        val deletarButton: Button =
            view.findViewById(R.id.deletarButton)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(
                R.layout.modelo_usuario,
                parent,
                false
            )

        return ViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {

        val produto = dataSet[position]

        holder.nome.text =
            produto.USUARIO_NOME

        holder.email.text =
            produto.USUARIO_EMAIL

        // EDITAR
        holder.editarButton.setOnClickListener {

            val intent = Intent(
                it.context,
                EditarUsuarioActivity::class.java
            )

            intent.putExtra(
                "USUARIO_ID",
                produto.USUARIO_ID
            )

            intent.putExtra(
                "USUARIO_NOME",
                produto.USUARIO_NOME
            )

            intent.putExtra(
                "USUARIO_EMAIL",
                produto.USUARIO_EMAIL
            )

            intent.putExtra(
                "USUARIO_SENHA",
                produto.USUARIO_SENHA
            )

            it.context.startActivity(intent)
        }

        // DELETAR
        holder.deletarButton.setOnClickListener {

            apiService.deletarUsuario(
                produto.USUARIO_ID
            ).enqueue(object : Callback<ResponseBody> {

                override fun onResponse(
                    call: Call<ResponseBody>,
                    response: Response<ResponseBody>
                ) {

                    val resposta =
                        response.body()?.string()

                    if (response.isSuccessful) {

                        val posicao =
                            holder.adapterPosition

                        dataSet.removeAt(posicao)

                        notifyItemRemoved(posicao)

                        notifyItemRangeChanged(
                            posicao,
                            dataSet.size
                        )

                        Toast.makeText(
                            it.context,
                            resposta,
                            Toast.LENGTH_LONG
                        ).show()

                    } else {

                        Toast.makeText(
                            it.context,
                            "Erro ao deletar",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                }

                override fun onFailure(
                    call: Call<ResponseBody>,
                    t: Throwable
                ) {

                    Toast.makeText(
                        it.context,
                        "Erro: ${t.message}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            })
        }
    }

    override fun getItemCount(): Int {

        return dataSet.size
    }
}