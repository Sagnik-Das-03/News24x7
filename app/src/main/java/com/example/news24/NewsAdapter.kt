package com.example.news24

import android.annotation.SuppressLint
import android.text.format.DateUtils
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions

class NewsAdapter(
    private val open: (News) -> Unit,
    private val share: (News) -> Unit
) : RecyclerView.Adapter<NewsAdapter.Holder>() {
    private var news = emptyList<News>()

    class Holder(view: View) : RecyclerView.ViewHolder(view) {
        val image: ImageView = view.findViewById(R.id.image)
        val source: TextView = view.findViewById(R.id.source)
        val title: TextView = view.findViewById(R.id.title)
        val description: TextView = view.findViewById(R.id.description)
        val share: View = view.findViewById(R.id.share)
    }

    // The whole list changes at once
    @SuppressLint("NotifyDataSetChanged")
    fun show(newNews: List<News>) {
        news = newNews
        notifyDataSetChanged()
    }

    override fun getItemCount() = news.size

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        Holder(LayoutInflater.from(parent.context).inflate(R.layout.news_item, parent, false))

    override fun onBindViewHolder(holder: Holder, position: Int) {
        val item = news[position]
        val time = DateUtils.getRelativeTimeSpanString(item.publishedAt.toEpochMilli())
        holder.source.text = holder.itemView.context.getString(R.string.source_time, item.source, time)
        holder.title.text = item.title
        holder.description.text = item.description
        holder.description.visibility = if (item.description.isEmpty()) View.GONE else View.VISIBLE
        holder.image.visibility = if (item.imageUrl == null) View.GONE else View.VISIBLE
        Glide.with(holder.image).load(item.imageUrl)
            .transition(DrawableTransitionOptions.withCrossFade())
            .error(R.color.soft)
            .into(holder.image)
        holder.itemView.setOnClickListener { open(item) }
        holder.share.setOnClickListener { share(item) }
    }
}
