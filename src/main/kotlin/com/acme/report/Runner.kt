package com.acme.report

import com.acme.report.Formatter as Fmt
import kotlin.math.max

class Runner {
    fun go(): String {
        val f = Fmt()
        val widest = max(40, 80)
        val body = f.render("weekly", width = widest)
        val lines = listOf(1, 2, 3).map { it * 2 }
        return body + lines.size
    }

    fun total(vararg scores: Int, label: String = "sum"): Int {
        return scores.sum()
    }
}
