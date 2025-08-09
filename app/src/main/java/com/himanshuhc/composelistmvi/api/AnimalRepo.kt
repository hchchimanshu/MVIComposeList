package com.himanshuhc.composelistmvi.api

class AnimalRepo(private val api: AnimalApi) {

    suspend fun getAnimals() = api.grtAnimals()
}