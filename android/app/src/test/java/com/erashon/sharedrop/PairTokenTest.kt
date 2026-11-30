package com.erashon.sharedrop

import com.erashon.sharedrop.core.Crypto
import com.erashon.sharedrop.core.hex
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class PairTokenTest {
    private val token = "0123456789abcdef0123456789abcdef"

    @Test fun acceptsUriAndLooseToken() {
        assertEquals(token, Crypto.parsePairToken("sharedrop://pair?t=$token"))
        assertEquals(token, Crypto.parsePairToken("  $token  "))
        assertEquals(token, Crypto.parsePairToken("0123-4567-89AB-CDEF-0123-4567-89ab-cdef"))
        assertEquals(token, Crypto.parsePairToken("0123 4567 89ab cdef 0123 4567 89ab cdef"))
    }

    @Test fun rejectsInvalid() {
        assertNull(Crypto.parsePairToken(""))
        assertNull(Crypto.parsePairToken("123456"))
        assertNull(Crypto.parsePairToken("sharedrop://pair?t=zzzz"))
        assertNull(Crypto.parsePairToken(token + "0"))
    }

    @Test fun secretMatchesDesktop() {
        // SHA256("sharedrop-qr:" + token): mismo cálculo que desktop/core/src/channel.rs.
        assertEquals(
            java.security.MessageDigest.getInstance("SHA-256").digest("sharedrop-qr:$token".toByteArray()).hex(),
            Crypto.qrSecret(token).hex(),
        )
    }
}
