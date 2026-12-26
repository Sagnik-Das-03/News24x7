package com.example.news24

import org.json.JSONObject
import java.time.Instant

data class News(
    val source: String,
    val title: String,
    val description: String,
    val url: String,
    val imageUrl: String?,
    val publishedAt: Instant
)

/** Reads the reply from newsapi.org, leaving out articles that were taken down and repeats. */
fun parseNews(reply: JSONObject): List<News> {
    val articles = reply.getJSONArray("articles")
    return (0 until articles.length()).map { articles.getJSONObject(it) }
        .filterNot { it.text("title") == null || it.text("title") == "[Removed]" }
        .map {
            News(
                source = it.getJSONObject("source").text("name").orEmpty(),
                title = it.text("title").orEmpty(),
                description = it.text("description").orEmpty(),
                url = it.getString("url"),
                imageUrl = it.text("urlToImage"),
                publishedAt = Instant.parse(it.getString("publishedAt"))
            )
        }
        .distinctBy { it.title }
}

// getString turns a missing value into the word "null"
private fun JSONObject.text(name: String) = if (isNull(name)) null else getString(name).ifBlank { null }
