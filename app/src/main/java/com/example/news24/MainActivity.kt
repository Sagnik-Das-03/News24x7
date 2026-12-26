package com.example.news24

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.browser.customtabs.CustomTabsIntent
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.RecyclerView
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import com.example.news24.NewsViewModel.Screen
import com.google.android.material.chip.Chip
import com.google.android.material.chip.ChipGroup

class MainActivity : AppCompatActivity() {
    private lateinit var model: NewsViewModel
    private val adapter = NewsAdapter(::open, ::share)
    private val list by lazy { findViewById<RecyclerView>(R.id.list) }
    private val refresh by lazy { findViewById<SwipeRefreshLayout>(R.id.refresh) }
    private val message by lazy { findViewById<TextView>(R.id.message) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        model = ViewModelProvider(this).get(NewsViewModel::class.java)
        list.adapter = adapter
        refresh.setOnRefreshListener { model.load() }
        refresh.setColorSchemeResources(R.color.accent)
        showCountries()
        showCategories()
        model.screen.observe(this, ::render)
    }

    private fun showCountries() = findViewById<AutoCompleteTextView>(R.id.country).run {
        setText(model.country.name, false)
        setAdapter(ArrayAdapter(this@MainActivity, R.layout.country_item, COUNTRIES))
        setOnItemClickListener { menu, _, position, _ ->
            model.choose(newCountry = menu.getItemAtPosition(position) as Country)
        }
    }

    private fun showCategories() {
        val group = findViewById<ChipGroup>(R.id.categories)
        Category.values().forEach { category ->
            val chip = layoutInflater.inflate(R.layout.category_chip, group, false) as Chip
            chip.id = View.generateViewId()
            chip.setText(category.label)
            chip.isSaveEnabled = false
            group.addView(chip)
            chip.isChecked = category == model.category
            chip.setOnClickListener { model.choose(newCategory = category) }
        }
    }

    private fun render(screen: Screen) {
        refresh.isRefreshing = screen == Screen.Loading
        message.visibility = if (screen is Screen.Message) View.VISIBLE else View.GONE
        when (screen) {
            is Screen.Message -> {
                message.setText(screen.text)
                adapter.show(emptyList())
            }
            is Screen.Showing -> {
                adapter.show(screen.news)
                list.scrollToPosition(0)
            }
            Screen.Loading -> Unit
        }
    }

    private fun open(news: News) =
        CustomTabsIntent.Builder().setShowTitle(true).build().launchUrl(this, Uri.parse(news.url))

    private fun share(news: News) {
        val text = getString(R.string.share_text, news.title, news.url)
        val send = Intent(Intent.ACTION_SEND).setType("text/plain").putExtra(Intent.EXTRA_TEXT, text)
        startActivity(Intent.createChooser(send, getString(R.string.share_title)))
    }
}
