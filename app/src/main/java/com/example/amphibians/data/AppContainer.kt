package com.example.amphibians.data

import com.example.amphibians.network.AmphibianApiService
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

interface AppContainer {
     val amphibianDetailsRepository: AmphibianDetailsRepository
}

class DefaultAppContainer : AppContainer {
    private val baseUrl = "https://android-kotlin-fun-mars-server.appspot.com/"

    private val retrofit = Retrofit.Builder()
        .addConverterFactory(GsonConverterFactory.create())
        .baseUrl(baseUrl)
        .build()

    private val retrofitService: AmphibianApiService by lazy {
        retrofit.create(AmphibianApiService::class.java)
    }

    override val amphibianDetailsRepository: AmphibianDetailsRepository by lazy {
        NetworkAmphibianDetailsRepository(retrofitService)
    }
}