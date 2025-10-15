package edu.ucne.prioridadesapp.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import edu.ucne.prioridadesapp.data.local.repository.PrioridadRepositoryImpl
import edu.ucne.prioridadesapp.domain.repository.PrioridadRepository
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class AppBindsModule {

    @Binds
    @Singleton
    abstract fun bindPrioridadRepository(
        impl: PrioridadRepositoryImpl
    ): PrioridadRepository
}
