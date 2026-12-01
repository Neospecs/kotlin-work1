// COMP2850 Portfolio: Week 3
// Functions for working with triangle geometry

import kotlin.math.sqrt

typealias Triangle = Triple<Double,Double,Double>

// Add isValidTriangle() and triangleArea() functions here

fun isValidTriangle(tri1: Triangle): Boolean {
    val (a, b, c) = tri1
    if (a <= 0 || b <= 0 || c <= 0) {
        return false
    }
    return (a + b > c) && (a + c > b) && (b + c > a)
}

fun triangleArea(tri2: Triangle): Double {
    require(isValidTriangle(tri2)) { "Invalid triangle" }
    val (a, b, c) = tri2
    val s = (a + b + c) / 2.0
    return sqrt(s * (s - a) * (s - b) * (s - c))
}
