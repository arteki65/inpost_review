package dev.aptewicz.inpostreview.library.log

import android.util.Log
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Inject

interface LoggerService {
    fun hiltDebug(msg: String)

    fun stateDebug(msg: String)
}

class LoggerServiceImpl
    @Inject
    constructor() : LoggerService {
        override fun hiltDebug(msg: String) {
            Log.d("Hilt", msg)
        }

        override fun stateDebug(msg: String) {
            Log.d("State", msg)
        }
    }

@Module
@InstallIn(SingletonComponent::class)
abstract class LoggerModule {
    @Binds
    abstract fun bindLoggerService(loggerServiceImpl: LoggerServiceImpl): LoggerService
}
