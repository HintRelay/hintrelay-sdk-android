package com.hintrelay.sdk

import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

class HintRelayProjectTest {
    @Test
    fun trimsPublicKeys() {
        assertEquals("example", HintRelayProject(" example ").projectKey)
    }

    @Test
    fun rejectsBlankKeys() {
        assertThrows(IllegalArgumentException::class.java) { HintRelayProject(" \n ") }
    }
}
