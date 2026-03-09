package com.example.spacexapp.domain.model

data class Rocket(
    val id: String,
    val name: String,
    val description: String,
    val country: String,
    val company: String,
    val firstFlight: String,
    val isActive: Boolean,
    val costPerLaunch: String,
    val successRatePct: Int,
    val heightMeters: String,
    val diameterMeters: String,
    val massKg: String,
    val stages: Int,
    val boosters: Int,
    val images: List<String>,
    val wikipediaUrl: String,
    val payloadWeights: List<RocketPayload>,
    val enginesInfo: EnginesInfo,
    val landingLegsCount: Int,
    val landingLegsMaterial: String,
    val type: String,
    val ageYears: Int,
    val statusLabel: String
)

data class RocketPayload(
    val name: String,
    val kg: Int
)

data class EnginesInfo(
    val count: Int,
    val type: String,
    val propellant1: String,
    val propellant2: String,
    val thrustSeaLevelKn: String
)