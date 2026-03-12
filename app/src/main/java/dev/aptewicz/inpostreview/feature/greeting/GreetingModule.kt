package dev.aptewicz.inpostreview.feature.greeting

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import dev.aptewicz.inpostreview.feature.greeting.service.GreetingService
import dev.aptewicz.inpostreview.feature.greeting.service.GreetingServiceImpl
import dev.aptewicz.inpostreview.feature.greeting.service.TravelService
import dev.aptewicz.inpostreview.feature.greeting.service.TravelServiceImpl

@Module
@InstallIn(ViewModelComponent::class)
abstract class GreetingModule {
    @Binds
    abstract fun bindGreetingService(greetingServiceImpl: GreetingServiceImpl): GreetingService

    @Binds
    abstract fun bindTravelService(travelServiceImpl: TravelServiceImpl): TravelService
}
