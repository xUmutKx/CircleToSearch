package com.umutk.pulse.extras.notes

import android.content.Context

/** What is saved from a search ("Save"): kept in the app's own list (Pulse puts it in its notes). */
object PulseSaves {
    fun add(c: Context, text: String, source: String, url: String? = null) {
        val p = c.getSharedPreferences("cts_saves", Context.MODE_PRIVATE)
        val row = org.json.JSONObject().put("text", text).put("source", source).put("url", url ?: "").put("at", System.currentTimeMillis())
        val all = runCatching { org.json.JSONArray(p.getString("list", "[]")) }.getOrDefault(org.json.JSONArray())
        all.put(row)
        p.edit().putString("list", all.toString()).apply()
    }
}
