package com.example.spacexapp.data.api

import com.example.spacexapp.data.model.RocketDto
import retrofit2.http.GET
import retrofit2.http.Path

interface SpaceXApi {

    @GET("rockets")
    suspend fun getRockets(): List<RocketDto>

    @GET("rockets/{id}")
    suspend fun getRocketById(@Path("id") id: String): RocketDto
}