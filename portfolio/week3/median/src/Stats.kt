// COMP2850 Portfolio: Week 3

fun median(values: List<Float>): Float {
    val sorted = values.sorted()
    val n = sorted.size
    if (n == 0) throw IllegalArgumentException("List is empty")
    if (n % 2 == 1) {
        return sorted[n / 2]
    } else {
        val mid1 = sorted[n / 2 - 1]
        val mid2 = sorted[n / 2]
        return (mid1 + mid2) / 2.0f
    }
}
