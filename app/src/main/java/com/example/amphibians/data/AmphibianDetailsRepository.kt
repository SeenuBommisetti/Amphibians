package com.example.amphibians.data

import com.example.amphibians.network.Amphibian
import com.example.amphibians.network.AmphibianApiService

interface AmphibianDetailsRepository {
    suspend fun getAmphibiansDetails(): List<Amphibian>

}

class NetworkAmphibianDetailsRepository(
    val amphibianApiService: AmphibianApiService
) : AmphibianDetailsRepository {
    override suspend fun getAmphibiansDetails(): List<Amphibian> = amphibianApiService.getAmphibians()
}