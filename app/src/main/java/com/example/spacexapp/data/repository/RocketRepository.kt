package com.example.spacexapp.data.repository

import com.example.spacexapp.data.api.SpaceXApi
import com.example.spacexapp.data.model.RocketDto
import com.example.spacexapp.domain.model.EnginesInfo
import com.example.spacexapp.domain.model.Rocket
import com.example.spacexapp.domain.model.RocketPayload
import java.text.NumberFormat
import java.time.LocalDate
import java.time.Year
import java.util.Locale
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class RocketRepository @Inject constructor(
    private val api: SpaceXApi
) {
    private var cachedRockets: List<Rocket>? = null

    suspend fun getRockets(): Result<List<Rocket>> {
        return try {
            val rockets = api.getRockets().map { it.toDomain() }
            cachedRockets = rockets
            Result.success(rockets)
        } catch (e: Exception) {
            val cached = cachedRockets
            if (cached != null) Result.success(cached)
            else Result.failure(e)
        }
    }

    suspend fun getRocketById(id: String): Result<Rocket> {
        return try {
            Result.success(api.getRocketById(id).toDomain())
        } catch (e: Exception) {
            val fromCache = cachedRockets?.find { it.id == id }
            if (fromCache != null) Result.success(fromCache)
            else Result.failure(e)
        }
    }

    private fun RocketDto.toDomain(): Rocket {
        val currencyFmt = NumberFormat.getCurrencyInstance(Locale.US)
        val firstFlightDate = try {
            LocalDate.parse(firstFlight ?: "2000-01-01")
        } catch (e: Exception) {
            LocalDate.of(2000, 1, 1)
        }
        val ageYears = Year.now().value - firstFlightDate.year

        return Rocket(
            id = id,
            name = name ?: "Unknown",
            description = description ?: "",
            country = country ?: "Unknown",
            company = company ?: "Unknown",
            firstFlight = firstFlightDate.toString(),
            isActive = active ?: false,
            costPerLaunch = if ((costPerLaunch ?: 0L) > 0L)
                currencyFmt.format(costPerLaunch) else "N/A",
            successRatePct = successRatePct ?: 0,
            heightMeters = height?.meters?.let { "%.1f m".format(it) } ?: "N/A",
            diameterMeters = diameter?.meters?.let { "%.1f m".format(it) } ?: "N/A",
            massKg = mass?.kg?.let { "%,d kg".format(it) } ?: "N/A",
            stages = stages ?: 0,
            boosters = boosters ?: 0,
            images = flickrImages ?: emptyList(),
            wikipediaUrl = wikipedia ?: "",
            payloadWeights = payloadWeights?.map {
                RocketPayload(name = it.name ?: "Unknown", kg = it.kg ?: 0)
            } ?: emptyList(),
            enginesInfo = EnginesInfo(
                count = engines?.number ?: 0,
                type = listOfNotNull(engines?.type, engines?.version)
                    .joinToString(" ").ifBlank { "N/A" },
                propellant1 = engines?.propellant1 ?: "N/A",
                propellant2 = engines?.propellant2 ?: "N/A",
                thrustSeaLevelKn = engines?.thrustSeaLevel?.kn
                    ?.let { "%.0f kN".format(it) } ?: "N/A"
            ),
            landingLegsCount = landingLegs?.number ?: 0,
            landingLegsMaterial = landingLegs?.material ?: "N/A",
            type = type ?: "rocket",
            ageYears = ageYears,
            statusLabel = if (active == true) "✅ Active" else "🔴 Retired"
        )
    }
}