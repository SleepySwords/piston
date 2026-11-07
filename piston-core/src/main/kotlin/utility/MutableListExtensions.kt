package dev.sleepyswords.piston.utility

fun <T> MutableList<T>.removeSwap(index: Int): T {
    val lastIndex = size - 1
    val removed = this[index]

    if (index != lastIndex) {
        this[index] = this[lastIndex]
    }

    removeLast()
    return removed
}
