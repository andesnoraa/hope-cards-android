package com.aaronsedna.hopecards.data

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class DailyHopeInterstitialPolicyTest {
    @Test fun aCompletedDailyHopeCanShowAfterTheGlobalCooldown() {
        assertFalse(DailyHopeInterstitialPolicy.shouldShow(InterstitialPolicy.MIN_INTERVAL_MS - 1))
        assertTrue(DailyHopeInterstitialPolicy.shouldShow(InterstitialPolicy.MIN_INTERVAL_MS))
    }
}
