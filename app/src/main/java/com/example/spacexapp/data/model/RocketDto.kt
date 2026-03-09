package com.example.spacexapp.data.model

import com.google.gson.annotations.SerializedName

data class RocketDto(
    @SerializedName("id") val id: String,
    @SerializedName("name") val name: String?,
    @SerializedName("description") val description: String?,
    @SerializedName("country") val country: String?,
    @SerializedName("company") val company: String?,
    @SerializedName("first_flight") val firstFlight: String?,
    @SerializedName("active") val active: Boolean?,
    @SerializedName("cost_per_launch") val costPerLaunch: Long?,
    @SerializedName("success_rate_pct") val successRatePct: Int?,
    @SerializedName("height") val height: DimensionDto?,
    @SerializedName("diameter") val diameter: DimensionDto?,
    @SerializedName("mass") val mass: MassDto?,
    @SerializedName("stages") val stages: Int?,
    @SerializedName("boosters") val boosters: Int?,
    @SerializedName("flickr_images") val flickrImages: List<String>?,
    @SerializedName("wikipedia") val wikipedia: String?,
    @SerializedName("payload_weights") val payloadWeights: List<PayloadWeightDto>?,
    @SerializedName("engines") val engines: EnginesDto?,
    @SerializedName("landing_legs") val landingLegs: LandingLegsDto?,
    @SerializedName("type") val type: String?
)

data class DimensionDto(
    @SerializedName("meters") val meters: Double?,
    @SerializedName("feet") val feet: Double?
)

data class MassDto(
    @SerializedName("kg") val kg: Long?,
    @SerializedName("lb") val lb: Long?
)

data class PayloadWeightDto(
    @SerializedName("id") val id: String?,
    @SerializedName("name") val name: String?,
    @SerializedName("kg") val kg: Int?,
    @SerializedName("lb") val lb: Int?
)

data class EnginesDto(
    @SerializedName("number") val number: Int?,
    @SerializedName("type") val type: String?,
    @SerializedName("version") val version: String?,
    @SerializedName("propellant_1") val propellant1: String?,
    @SerializedName("propellant_2") val propellant2: String?,
    @SerializedName("thrust_sea_level") val thrustSeaLevel: ThrustDto?
)

data class ThrustDto(
    @SerializedName("kN") val kn: Double?
)

data class LandingLegsDto(
    @SerializedName("number") val number: Int?,
    @SerializedName("material") val material: String?
)