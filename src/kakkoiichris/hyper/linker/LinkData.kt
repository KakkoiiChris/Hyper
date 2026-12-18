/* 𝓚𝓪𝓴𝓴𝓸𝓲𝓲𝓒𝓱𝓻𝓲𝓼 𝓟𝓻𝓸𝓾𝓭𝓵𝔂 𝓟𝓻𝓮𝓼𝓮𝓷𝓽𝓼 𝓽𝓱𝓮
 *  ▄▄▄  ▄▄▄
 * █▀██  ██
 *   ██████   ██ ██  ████▄  ▄█▀█▄  ████▄
 *   ██  ██   ██▄██  ██ ██  ██▄█▀  ██
 * ▀██▀  ▀██▄▄▄▀██▀▄▄████▀▄▄▀█▄▄▄▄▄█▀
 *              ██   ██
 *            ▀▀▀    ▀
 *       𝓟𝓻𝓸𝓰𝓻𝓪𝓶𝓶𝓲𝓷𝓰 𝓛𝓪𝓷𝓰𝓾𝓪𝓰𝓮
 *             𝓔𝓼𝓽𝓭. 2018
 */
package kakkoiichris.hyper.linker

/**
 * Hyper > LinkData.kt
 * Copyright (C) 2018, KakkoiiChris
 * Friday, December 18, 2026, 00:53:03
 *
 * @author Christian Bryce Alexander
 */
class LinkData private constructor(private val arguments: MutableMap<Int, Any>) {
    private var i = 0

    fun nextBool() =
        arguments[i++] as Boolean

    fun nextFloat() =
        arguments[i++] as Double

    fun nextInt() =
        arguments[i++] as Int

    fun nextChar() =
        arguments[i++] as Char

    fun nextString() =
        arguments[i++] as String

    companion object {
        fun parse(format: String, values: Values): LinkData? {
            val arguments = mutableMapOf<Int, Any>()

            val parseOrder = format.uppercase().withIndex().reversed()

            var j = 0

            for ((i, c) in parseOrder) {
                arguments[i] = when (c) {
                    'B'  -> values[j++] != 0.0

                    'F'  -> values[j++]

                    'I'  -> values[j++].toInt()

                    'C'  -> values[j++].toInt().toChar()

                    'S'  -> {
                        val (string, end) = scanString(values, j)

                        j = end

                        string
                    }

                    else -> return null
                }
            }

            return LinkData(arguments)
        }

        private fun scanString(values: List<Double>, start: Int = 0): StringScan {
            var i = start

            val size = values[i++]

            val result = buildString {
                repeat(size.toInt()) {
                    append(values[i++].toInt().toChar())
                }
            }

            return StringScan(result, i)
        }

        private data class StringScan(val string: String, val end: Int)
    }
}