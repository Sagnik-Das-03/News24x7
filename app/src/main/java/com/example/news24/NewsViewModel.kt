package com.example.news24

import android.app.Application
import android.content.Context
import android.net.Uri
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley
import org.json.JSONException
import java.time.format.DateTimeParseException

private const val API = "https://newsapi.org/v2"

class NewsViewModel(app: Application) : AndroidViewModel(app) {
    sealed class Screen {
        object Loading : Screen()
        data class Message(val text: Int) : Screen()
        data class Showing(val news: List<News>) : Screen()
    }

    val screen = MutableLiveData<Screen>()
    private val queue = Volley.newRequestQueue(app)
    private val saved = app.getSharedPreferences("choices", Context.MODE_PRIVATE)

    var country = COUNTRIES.first { it.code == saved.getString("country", "us") }
        private set
    var category = Category.valueOf(saved.getString("category", null) ?: Category.TECHNOLOGY.name)
        private set

    init {
        load()
    }

    fun choose(newCountry: Country = country, newCategory: Category = category) {
        if (newCountry == country && newCategory == category) return
        country = newCountry
        category = newCategory
        saved.edit().putString("country", country.code).putString("category", category.name).apply()
        load()
    }

    fun load() {
        if (BuildConfig.NEWS_API_KEY.isEmpty()) {
            screen.value = Screen.Message(R.string.no_key)
            return
        }
        queue.cancelAll(this)
        screen.value = Screen.Loading
        val request = object : JsonObjectRequest(Method.GET, newsUrl(country, category), null, { reply ->
            screen.value = try {
                val news = parseNews(reply)
                if (news.isEmpty()) Screen.Message(R.string.no_news) else Screen.Showing(news)
            } catch (e: JSONException) {
                Screen.Message(R.string.failed)
            } catch (e: DateTimeParseException) {
                Screen.Message(R.string.failed)
            }
        }, { error ->
            val limit = error.networkResponse?.statusCode == 429
            screen.value = Screen.Message(if (limit) R.string.limit else R.string.failed)
        }) {
            override fun getHeaders() = mapOf("X-Api-Key" to BuildConfig.NEWS_API_KEY, "User-Agent" to "News24x7")
        }
        request.tag = this
        queue.add(request)
    }

    override fun onCleared() = queue.stop()
}

/** The service only keeps headlines for the US, so for other countries it is searched for recent articles. */
fun newsUrl(country: Country, category: Category): String =
    if (country.code == "us") {
        "$API/top-headlines?country=us&category=${category.name.lowercase()}&pageSize=40"
    } else {
        val query = Uri.encode("+\"${country.name}\" AND (${category.search})")
        "$API/everything?q=$query&searchIn=title,description&language=en&sortBy=publishedAt&pageSize=40"
    }
