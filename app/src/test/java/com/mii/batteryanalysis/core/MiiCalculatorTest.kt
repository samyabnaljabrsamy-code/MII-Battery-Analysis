
package com.mii.batteryanalysis.core

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Assert.assertNotNull
import org.junit.Test

class MiiCalculatorTest {

    private val tolerance = 1e-9

    @Test
    fun correctedBAt25CEqualsBaseB() {
        val result = MiiCalculator.calculate(
            v0 = 13.0,
            r0 = 0.01,
            current = -10.0,
            iref = 20.0,
            baseB = 0.5,
            temperatureCelsius = 25.0
        )

        assertEquals(0.5, result.correctedB, tolerance)
    }

    @Test
    fun dischargeCurrentReducesEffectiveResistance() {
        val result = MiiCalculator.calculate(
            v0 = 13.0,
            r0 = 0.01,
            current = -10.0,
            iref = 20.0,
            baseB = 0.5,
            temperatureCelsius = 25.0
        )

        assertTrue(result.effectiveResistance < 0.01)
    }

    @Test
    fun chargeCurrentIncreasesEffectiveResistance() {
        val result = MiiCalculator.calculate(
            v0 = 13.0,
            r0 = 0.01,
            current = 10.0,
            iref = 20.0,
            baseB = 0.5,
            temperatureCelsius = 25.0
        )

        assertTrue(result.effectiveResistance > 0.01)
    }

    @Test
    fun predictedVoltageIsCalculatedCorrectly() {
        val result = MiiCalculator.calculate(
            v0 = 13.0,
            r0 = 0.01,
            current = -10.0,
            iref = 20.0,
            baseB = 0.0,
            temperatureCelsius = 25.0
        )

        assertEquals(12.9, result.predictedVoltage, tolerance)
    }

    @Test
    fun absoluteErrorIsCalculatedCorrectly() {
        val result = MiiCalculator.calculate(
            v0 = 13.0,
            r0 = 0.01,
            current = -10.0,
            iref = 20.0,
            baseB = 0.0,
            temperatureCelsius = 25.0,
            measuredVoltage = 12.95
        )

        assertNotNull(result.absoluteError)
        assertEquals(0.05, result.absoluteError!!, tolerance)
    }

    @Test(expected = IllegalArgumentException::class)
    fun zeroR0IsRejected() {
        MiiCalculator.calculate(
            v0 = 13.0,
            r0 = 0.0,
            current = -10.0,
            iref = 20.0,
            baseB = 0.5,
            temperatureCelsius = 25.0
        )
    }

    @Test(expected = IllegalArgumentException::class)
    fun zeroIrefIsRejected() {
        MiiCalculator.calculate(
            v0 = 13.0,
            r0 = 0.01,
            current = -10.0,
            iref = 0.0,
            baseB = 0.5,
            temperatureCelsius = 25.0
        )
    }

    @Test(expected = IllegalArgumentException::class)
    fun negativeBaseBIsRejected() {
        MiiCalculator.calculate(
            v0 = 13.0,
            r0 = 0.01,
            current = -10.0,
            iref = 20.0,
            baseB = -0.5,
            temperatureCelsius = 25.0
        )
    }
}
