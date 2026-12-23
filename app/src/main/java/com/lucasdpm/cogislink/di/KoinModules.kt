package com.lucasdpm.cogislink.di

import androidx.room.Room
import com.google.android.gms.location.LocationServices
import com.lucasdpm.cogislink.data.datebase.CogisLinkDatabase
import com.lucasdpm.cogislink.data.repository.AuthRepository
import com.lucasdpm.cogislink.data.repository.AuthRepositoryImpl
import com.lucasdpm.cogislink.data.repository.DeckRepository
import com.lucasdpm.cogislink.data.repository.DeckRepositoryImpl
import com.lucasdpm.cogislink.data.repository.FlashcardRepository
import com.lucasdpm.cogislink.data.repository.FlashcardRepositoryImpl
import com.lucasdpm.cogislink.data.repository.StudyContextRepository
import com.lucasdpm.cogislink.data.repository.StudyContextRepositoryImpl
import com.lucasdpm.cogislink.data.repository.TermsRepository
import com.lucasdpm.cogislink.data.repository.TermsRepositoryImpl
import com.lucasdpm.cogislink.data.repository.UserRepository
import com.lucasdpm.cogislink.data.repository.UserRepositoryImpl
import com.lucasdpm.cogislink.data.remote.CogisLinkRemoteDataSource
import com.lucasdpm.cogislink.data.service.AndroidGeofenceManager
import com.lucasdpm.cogislink.data.service.AndroidNetworkMonitor
import com.lucasdpm.cogislink.data.service.AndroidSyncManager
import com.lucasdpm.cogislink.data.service.KtorAIService
import com.lucasdpm.cogislink.data.service.SystemNotificationService
import com.lucasdpm.cogislink.domain.repository.AIService
import com.lucasdpm.cogislink.domain.repository.NetworkMonitor
import com.lucasdpm.cogislink.domain.service.AppNotificationService
import com.lucasdpm.cogislink.domain.service.GeofenceManager
import com.lucasdpm.cogislink.domain.service.SyncManager
import com.lucasdpm.cogislink.domain.usecase.CalculateDeckReviewCountUseCase
import com.lucasdpm.cogislink.domain.usecase.CalculateDifficultyLevelUseCase
import com.lucasdpm.cogislink.domain.usecase.CalculateSM2UseCase
import com.lucasdpm.cogislink.domain.usecase.CalculateUserRankingUseCase
import com.lucasdpm.cogislink.domain.usecase.UpdateUserStatsUseCase
import com.lucasdpm.cogislink.domain.usecase.ValidateBasicAnswerUseCase
import com.lucasdpm.cogislink.ui.viewmodels.AuthViewModel
import com.lucasdpm.cogislink.ui.viewmodels.ContextFormViewModel
import com.lucasdpm.cogislink.ui.viewmodels.DeckFormViewModel
import com.lucasdpm.cogislink.ui.viewmodels.DeckViewModel
import com.lucasdpm.cogislink.ui.viewmodels.FlashcardFormViewModel
import com.lucasdpm.cogislink.ui.viewmodels.StudySessionViewModel
import com.lucasdpm.cogislink.ui.viewmodels.HomeViewModel
import com.lucasdpm.cogislink.ui.viewmodels.IAGeneratorViewModel
import com.lucasdpm.cogislink.ui.viewmodels.ProfileViewModel
import com.lucasdpm.cogislink.ui.viewmodels.SettingsViewModel
import com.lucasdpm.cogislink.ui.viewmodels.ChangePasswordViewModel
import com.lucasdpm.cogislink.ui.viewmodels.TermsViewModel
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import io.ktor.client.HttpClient
import io.ktor.client.engine.android.Android
import io.ktor.client.plugins.DefaultRequest
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logging
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val networkModule = module {
    single { FirebaseAuth.getInstance() }
    single { FirebaseFirestore.getInstance() }
    single {
        HttpClient(Android) {
            install(ContentNegotiation) {
                json(Json {
                    prettyPrint = true
                    isLenient = true
                    ignoreUnknownKeys = true
                })
            }
            install(HttpTimeout) {
                requestTimeoutMillis = 180000 // 3 minutos para suportar geração de múltiplos flashcards
                connectTimeoutMillis = 60000
                socketTimeoutMillis = 180000
            }
            install(Logging) {
                level = LogLevel.ALL
            }
            install(DefaultRequest) {
                contentType(ContentType.Application.Json)
            }
        }
    }
}

val repositoryModule = module {
    singleOf(::CogisLinkRemoteDataSource)
    singleOf(::AuthRepositoryImpl) { bind<AuthRepository>() }
    single { get<CogisLinkDatabase>() }
    singleOf(::UserRepositoryImpl) { bind<UserRepository>() }
    singleOf(::DeckRepositoryImpl) { bind<DeckRepository>() }
    singleOf(::FlashcardRepositoryImpl) { bind<FlashcardRepository>() }
    singleOf(::StudyContextRepositoryImpl) { bind<StudyContextRepository>() }
    singleOf(::TermsRepositoryImpl) { bind<TermsRepository>() }
    singleOf(::KtorAIService) { bind<AIService>() }
    singleOf(::AndroidGeofenceManager) { bind<GeofenceManager>() }
    singleOf(::AndroidSyncManager) { bind<SyncManager>() }
    singleOf(::SystemNotificationService)
}

val domainModule = module {
    singleOf(::AppNotificationService)
    singleOf(::AndroidNetworkMonitor) { bind<NetworkMonitor>() }
    factoryOf(::CalculateDifficultyLevelUseCase)
    factoryOf(::CalculateDeckReviewCountUseCase)
    factoryOf(::CalculateUserRankingUseCase)
    factoryOf(::UpdateUserStatsUseCase)
    factoryOf(::ValidateBasicAnswerUseCase)
    factoryOf(::CalculateSM2UseCase)
}

val viewModelModule = module {
    viewModelOf(::AuthViewModel)
    viewModelOf(::ContextFormViewModel)
    viewModelOf(::HomeViewModel)
    viewModelOf(::ProfileViewModel)
    viewModelOf(::DeckViewModel)
    viewModelOf(::DeckFormViewModel)
    viewModelOf(::FlashcardFormViewModel)
    viewModelOf(::StudySessionViewModel)
    viewModelOf(::TermsViewModel)
    viewModelOf(::IAGeneratorViewModel)
    viewModelOf(::SettingsViewModel)
    viewModelOf(::ChangePasswordViewModel)
}

val databaseModule = module {
    single {
        Room.databaseBuilder(
            androidContext(),
            CogisLinkDatabase::class.java,
            "cogislink_db"
        ).fallbackToDestructiveMigration(true)
            .build()
    }
    single { LocationServices.getFusedLocationProviderClient(androidContext()) }
    single { get<CogisLinkDatabase>().userDao() }
    single { get<CogisLinkDatabase>().deckDao() }
    single { get<CogisLinkDatabase>().flashcardDao() }
    single { get<CogisLinkDatabase>().userStatsDao() }
    single { get<CogisLinkDatabase>().flashcardStatsDao() }
    single { get<CogisLinkDatabase>().studyContextDao() }
}

val appModule = listOf(
    networkModule,
    repositoryModule,
    domainModule,
    viewModelModule,
    databaseModule
)
