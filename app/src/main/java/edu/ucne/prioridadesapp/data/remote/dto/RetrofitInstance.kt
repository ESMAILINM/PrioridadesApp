package edu.ucne.prioridadesapp.data.remote.dto

import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import edu.ucne.prioridadesapp.data.remote.PrioridadApi

object RetrofitInstance {
    private const val BASE_URL = "https://prioridadesapp-api-d0c9d7edcnfbebe4.canadacentral-01.azurewebsites.net"

    private val moshi = Moshi.Builder()
        .add(KotlinJsonAdapterFactory())
        .build()

    val api: PrioridadApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .build()
            .create(PrioridadApi::class.java)
    }
}
