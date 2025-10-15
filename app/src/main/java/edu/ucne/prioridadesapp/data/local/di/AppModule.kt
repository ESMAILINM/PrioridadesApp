package edu.ucne.prioridadesapp.di

import android.content.Context
import androidx.room.Room
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import edu.ucne.prioridadesapp.data.local.dao.PrioridadDao
import edu.ucne.prioridadesapp.data.local.database.PrioridadesDataBase
import edu.ucne.prioridadesapp.data.remote.PrioridadApi
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppProvidesModule {

    private const val BASE_URL = "https://prioridadesapp-api-d0c9d7edcnfbebe4.canadacentral-01.azurewebsites.net" // 🔁 Reemplaza con tu URL real

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): PrioridadesDataBase {
        return Room.databaseBuilder(
            context,
            PrioridadesDataBase::class.java,
            "Prioridades.db"
        ).fallbackToDestructiveMigration()
            .build()
    }

    @Provides
    @Singleton
    fun providePrioridadDao(db: PrioridadesDataBase): PrioridadDao = db.prioridadDao()

    @Provides
    @Singleton
    fun provideMoshi(): Moshi = Moshi.Builder()
        .add(KotlinJsonAdapterFactory())
        .build()

    @Provides
    @Singleton
    fun provideRetrofit(moshi: Moshi): Retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(MoshiConverterFactory.create(moshi))
        .build()

    @Provides
    @Singleton
    fun providePrioridadApi(retrofit: Retrofit): PrioridadApi =
        retrofit.create(PrioridadApi::class.java)
}
