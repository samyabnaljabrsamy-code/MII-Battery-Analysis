
package com.mii.batteryanalysis.core

import kotlin.math.abs
import kotlin.math.exp

/**
 * MII Battery Calculation Engine
 *
 * Temperature-corrected calibration coefficient.
 * Negative current = Discharge.
 * Positive current = Charge.
 */
object MiiCalculator {

    private const val GAS_CONSTANT = 8.314
    private const val REFERENCE_TEMPERATURE = 298.15
    private const val ACTIVATION_ENERGY = 22700.0

    data class Result(
        val correctedB: Double,
        val effectiveResistance: Double,
        val predictedVoltage: Double,
        val absoluteError: Double?
    )

    fun calculate(
        v0: Double,
        r0: Double,
        current: Double,
        iref: Double,
        baseB: Double,
        temperatureCelsius: Double,
        measuredVoltage: Double? = null
    ): Result {

        require(v0.isFinite()) {
            "Invalid initial voltage"
        }

        require(r0.isFinite() && r0 > 0.0) {
            "R0 must be greater than zero"
        }

        require(current.isFinite()) {
            "Invalid current"
        }

        require(iref.isFinite() && iref > 0.0) {
            "Iref must be greater than zero"
        }

        require(baseB.isFinite() && baseB >= 0.0) {
            "B must be zero or greater"
        }

        require(temperatureCelsius.isFinite()) {
            "Invalid temperature"
        }

        val temperatureKelvin = temperatureCelsius + 273.15

        require(temperatureKelvin > 0.0) {
            "Temperature must be above absolute zero"
        }

        val thermalExponent =
            (ACTIVATION_ENERGY / GAS_CONSTANT) *
            (
                1.0 / REFERENCE_TEMPERATURE -
                1.0 / temperatureKelvin
            )

        val correctedB = baseB * exp(thermalExponent)

        val currentExponent = correctedB * current / iref

        val effectiveResistance = r0 * exp(currentExponent)

        val predictedVoltage =
            v0 + current * effectiveResistance

        val absoluteError = measuredVoltage?.let {
            require(it.isFinite()) {
                "Invalid measured voltage"
            }

            abs(it - predictedVoltage)
        }

        return Result(
            correctedB = correctedB,
            effectiveResistance = effectiveResistance,
            predictedVoltage = predictedVoltage,
            absoluteError = absoluteError
        )
    }
}
