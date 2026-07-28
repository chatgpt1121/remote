package com.masterremote.app

import android.content.Context

object AcCodeDatabase {

    data class RawIrCode(val label: String, val pattern: IntArray)

    private var cached: List<RawIrCode>? = null

    fun loadAll(context: Context): List<RawIrCode> {
        cached?.let { return it }
        val result = mutableListOf<RawIrCode>()
        context.assets.open("ac_codes.txt").bufferedReader().useLines { lines ->
            for (line in lines) {
                if (line.isBlank()) continue
                val parts = line.split("\t")
                if (parts.size != 2) continue
                val label = parts[0]
                val pattern = parts[1].split(",").map { it.trim().toInt() }.toIntArray()
                result.add(RawIrCode(label, pattern))
            }
        }
        cached = result
        return result
    }
}
