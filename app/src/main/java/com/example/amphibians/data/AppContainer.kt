package com.example.amphibians.data

interface AppContainer {

    val amphibiansRepository: AmphibiansRepository
}

class AppDataContainer : AppContainer {

    private val amphibiansApiService: AmphibiansApiService by lazy {
        retrofit2.Retrofit.Builder()
            .baseUrl("https://android-kotlin-fun-mars-server.appspot.com/")
            .addConverterFactory(retrofit2.converter.gson.GsonConverterFactory.create())
            .build()
            .create(AmphibiansApiService::class.java)
    }

    override val amphibiansRepository: AmphibiansRepository by lazy {
        NetworkAmphibiansRepository(amphibiansApiService)
    }
}
