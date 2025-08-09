package com.himanshuhc.composelistmvi.api

import com.himanshuhc.composelistmvi.model.Animal
import retrofit2.http.GET

interface AnimalApi {

    @GET("animals.json")
    suspend fun grtAnimals(): List<Animal>

}