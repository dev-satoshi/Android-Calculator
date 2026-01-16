package com.example.calculator.core.di

import com.example.calculator.application.usecase.EvaluateExpressionUseCase
import com.example.calculator.domain.model.Calculator
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideCalculator(): Calculator = Calculator()

    @Provides
    @Singleton
    fun provideEvaluateExpressionUseCase(calculator: Calculator): EvaluateExpressionUseCase =
        EvaluateExpressionUseCase(calculator)
}
