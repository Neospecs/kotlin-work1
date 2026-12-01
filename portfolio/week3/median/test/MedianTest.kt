// COMP2850 Portfolio: Week 3
// Tests for median()

import io.kotest.core.spec.style.FreeSpec
import io.kotest.assertions.throwables.shouldThrow
import io.kotest.matchers.shouldBe
import io.kotest.matchers.floats.plusOrMinus

const val tolerance = 0.000001f

@Suppress("Unused")
class MedianTest : FreeSpec({
    "Exception when size=0" {
        shouldThrow<IllegalArgumentException> {
            median(listOf())
        }
    }

    // Write four more tests here
    "Median of 3 values" {
        val list = listOf(3.0f, 1.0f, 2.0f)
        median(list) shouldBe (2.0f plusOrMinus tolerance)
    }
    "Median of 4 values" {
        val list = listOf(4.0f, 1.0f, 2.0f, 3.0f)
        median(list) shouldBe (2.5f plusOrMinus tolerance)
    }
    "Median of 2 values" {
        val list = listOf(2.0f, 1.0f)
        median(list) shouldBe (1.5f plusOrMinus tolerance)
    }
    "Median of 1 value" {
        val list = listOf(5.0f)
        median(list) shouldBe (5.0f plusOrMinus tolerance)
    }
})
