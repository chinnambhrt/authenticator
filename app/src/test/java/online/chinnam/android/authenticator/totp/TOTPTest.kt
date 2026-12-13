package online.chinnam.android.authenticator.totp

import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

/**
 * Checks TOTP against the reference test vectors in RFC 6238, Appendix B.
 * The seeds are the ASCII strings from the RFC; codes are 8 digits, 30-second steps.
 */
class TOTPTest {

    private val sha1Seed = "12345678901234567890".toByteArray()
    private val sha256Seed = "12345678901234567890123456789012".toByteArray()
    private val sha512Seed =
        "1234567890123456789012345678901234567890123456789012345678901234".toByteArray()

    private val times = longArrayOf(59, 1111111109, 1111111111, 1234567890, 2000000000, 20000000000)

    private fun codes(seed: ByteArray, algorithm: String) = times.map {
        TOTP.generateTOTP(seed, it * 1000, algorithm, 30, 8)
    }

    @Test
    fun sha1MatchesRfc6238Vectors() {
        assertEquals(
            listOf("94287082", "07081804", "14050471", "89005924", "69279037", "65353130"),
            codes(sha1Seed, "HmacSHA1")
        )
    }

    @Test
    fun sha256MatchesRfc6238Vectors() {
        assertEquals(
            listOf("46119246", "68084774", "67062674", "91819424", "90698825", "77737706"),
            codes(sha256Seed, "HmacSHA256")
        )
    }

    @Test
    fun sha512MatchesRfc6238Vectors() {
        assertEquals(
            listOf("90693936", "25091201", "99943326", "93441116", "38618901", "47863826"),
            codes(sha512Seed, "HmacSHA512")
        )
    }

    @Test
    fun sixDigitCodesKeepLeadingZeros() {
        // The 8-digit code at t=1111111109 is 07081804; its 6-digit form is 081804.
        assertEquals("081804", TOTP.generateTOTP(sha1Seed, 1111111109L * 1000, "HmacSHA1", 30, 6))
    }

    @Test
    fun unsupportedAlgorithmIsRejected() {
        assertThrows(IllegalArgumentException::class.java) {
            TOTP.generateTOTP(sha1Seed, 0, "HmacMD5", 30, 6)
        }
    }
}
