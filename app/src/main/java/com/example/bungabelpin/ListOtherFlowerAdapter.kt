package com.example.bungabelpin

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.card.MaterialCardView

class ListOtherFlowerAdapter(private val listFlower: ArrayList<Flower>) : RecyclerView.Adapter<ListOtherFlowerAdapter.ListViewHolder>() {

    private lateinit var onItemClickCallback: OnItemClickCallback

    fun setOnItemClickCallback(onItemClickCallback: OnItemClickCallback) {
        this.onItemClickCallback = onItemClickCallback
    }

    class ListViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgPhoto: ImageView = itemView.findViewById(R.id.img_other_photo)
        val card: MaterialCardView = itemView as MaterialCardView
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ListViewHolder {
        val view: View = LayoutInflater.from(parent.context).inflate(R.layout.item_other_flower, parent, false)
        return ListViewHolder(view)
    }

    override fun onBindViewHolder(holder: ListViewHolder, position: Int) {
        val (name, description, photo) = listFlower[position]
        holder.imgPhoto.setImageResource(photo)
        
        // Alternating background colors
        if (position % 2 == 0) {
            holder.card.setCardBackgroundColor(android.graphics.Color.parseColor("#FADAD4")) // Pink
        } else {
            holder.card.setCardBackgroundColor(android.graphics.Color.parseColor("#FDF9E7")) // Yellow
        }

        holder.itemView.setOnClickListener {
            onItemClickCallback.onItemClicked(listFlower[holder.adapterPosition])
        }
    }

    override fun getItemCount(): Int = listFlower.size

    interface OnItemClickCallback {
        fun onItemClicked(data: Flower)
    }
}
