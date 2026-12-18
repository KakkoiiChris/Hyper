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

import kakkoiichris.hyper.cpu.CPU
import kakkoiichris.hyper.lang.lexer.Context
import kakkoiichris.hyper.lang.parser.DataType
import kakkoiichris.hyper.lang.parser.Expr
import kakkoiichris.hyper.lang.parser.Signature
import kakkoiichris.hyper.lang.util.hyperError
import java.io.File

/**
 * Hyper > Linker.kt
 * Copyright (C) 2018, KakkoiiChris
 * Friday, December 18, 2026, 00:47:52
 *
 * @author Christian Bryce Alexander
 */
typealias Values = List<Double>

typealias Method = (cpu: CPU, data: LinkData) -> Values

object Linker {
    private val links = mutableListOf<Link>()

    private val functionTable = mutableMapOf<Int, Function>()

    private val sources = mutableMapOf<String, File>()

    val void = listOf(0.0)

    init {
        val folder = File(javaClass.getResource("/")!!.toURI())

        val files = folder
            .listFiles()!!
            .filter { it.isFile && it.extension == "hyp" }

        for (file in files) {
            sources[file.nameWithoutExtension] = file
        }

        //links += listOf(Lang, Console, Math, Strings, Graphics)
    }

    fun addLink(link: Link) {
        links.add(link)
    }

    fun link() {
        for (link in links) {
            link.open(this)
        }
    }

    fun hasFile(name: String) =
        name in sources

    fun getFile(name: String) =
        sources[name]!!

    fun hasFunction(id: Int) =
        id in functionTable

    operator fun get(id: Int) =
        functionTable[id]

    fun addFunction(name: String, format: String = "", vararg params: DataType, method: Method) {
        val node = Expr.Name(Context.none(), name)

        val signature = Signature(node, params.toList())

        val function = Function(signature.toString(), format, method)

        functionTable[signature.toString().hashCode()] = function
    }

    class Function(private val signature: String, private val format: String, private val method: Method) {
        operator fun invoke(cpu: CPU, values: Values): Values {
            val data = LinkData.parse(format, values)
                ?: hyperError("Invalid format '$format' for '$signature' function link")

            return method.invoke(cpu, data)
        }
    }
}