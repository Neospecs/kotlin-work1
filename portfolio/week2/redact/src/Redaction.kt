// COMP2850 Portfolio: Week 2
// Function to redact sensitive information in a string

fun redact(input: String, redaction: String, ch: Char = 'X'): String {
    val Length = redaction.length
    var redacted = ""
    for (i in 0 until Length) {
        redacted += ch
    }
    return input.replace(redaction, redacted)
}
