package retrofit

import pogo.Item
import pogo.Items
import retrofit2.Response
import retrofit2.http.GET

interface Services {
    @GET ("etudiants")
    suspend fun getAllEtudiants(): Response<Items>

    @GET ( "etudiant/4" )
    suspend fun getEtudiants(): Response<Item>
}