package dev.aptewicz.inpostreview.feature.packageslist.respository

import dev.aptewicz.inpostreview.feature.packageslist.data.PackageData
import dev.aptewicz.inpostreview.feature.packageslist.service.PackagesListWebservice
import kotlinx.coroutines.delay
import kotlin.random.Random
import kotlin.time.Duration.Companion.milliseconds

interface PackagesRepository {
    suspend fun loadPackages(retryNumber: Int = 0): Result<List<PackageData>>
}

const val numberOfRetries = 5

class PackageRepositoryImpl
//    @Inject
    constructor(
        private val packagesListWebservice: PackagesListWebservice
    ) : PackagesRepository {
        override suspend fun loadPackages(retryNumber: Int): Result<List<PackageData>> {
            try {
                val packages = packagesListWebservice.fetchPackages()
                return Result.success(packages)
            } catch (e: Exception) {
                if (retryNumber == numberOfRetries) {
                    return Result.failure(e)
                }
                delay(Random.nextInt(1000).milliseconds)
                return loadPackages(retryNumber + 1)
            }
        }
    }
