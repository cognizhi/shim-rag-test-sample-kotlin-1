package com.acme.report

class Formatter {
    fun render(title: String, width: Int = 80): String {
        return title.take(width)
    }
}
