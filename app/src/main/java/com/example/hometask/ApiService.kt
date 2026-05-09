package com.example.hometask

import retrofit2.Call
import retrofit2.http.FormUrlEncoded
import retrofit2.http.Field
import retrofit2.http.GET
import retrofit2.http.POST
import okhttp3.ResponseBody

interface ApiService {

    // para obter a lista de usuarios
    @GET("usuarios.php")
    fun getUsuarios(): Call<List<Usuario>>


    // para incluir um usuario
    @FormUrlEncoded
    @POST("incluir_usuario.php")
    fun incluirUsuario(
        @Field("USUARIO_NOME") nome: String,
        @Field("USUARIO_EMAIL") email: String,
        @Field("USUARIO_SENHA") senha: String
    ): Call<ResponseBody>

    // para editar um usuario
    @FormUrlEncoded
    @POST("editar_usuario.php")
    fun editarUsuario(
        @Field("USUARIO_ID") id: Int,
        @Field("USUARIO_NOME") nome: String,
        @Field("USUARIO_EMAIL") email: String,
        @Field("USUARIO_SENHA") senha: String
    ): Call<ResponseBody>

    // para deletar um usuario
    @FormUrlEncoded
    @POST("deletar_usuario.php")
    fun deletarUsuario(
        @Field("USUARIO_ID") id: Int
    ): Call<ResponseBody>

}
