package dev.aptewicz.inpostreview.feature.packageslist.service

import dev.aptewicz.inpostreview.feature.packageslist.data.PackageData
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

interface PackagesListWebservice {
    suspend fun fetchPackages(): List<PackageData>
}

class PackageListWebserviceImpl
//    @Inject
    constructor() : PackagesListWebservice {
        override suspend fun fetchPackages(): List<PackageData> =
            withContext(Dispatchers.IO) {
                fetchData()
            }

        private suspend fun fetchData(): List<PackageData> {
            val result = mutableListOf<PackageData>()
            var id = 1L
            repeat(100) {
                result.add(
                    PackageData(
                        id = id++,
                        name = "package number $id"
                    )
                )
            }
            return result
        }
    }
