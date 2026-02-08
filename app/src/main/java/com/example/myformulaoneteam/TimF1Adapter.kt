package com.example.myformulaoneteam

import android.content.Intent
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import jp.wasabeef.glide.transformations.CropCircleTransformation
import kotlin.jvm.java

class TimF1Adapter (private val listTim: ArrayList<TimF1>) : RecyclerView.Adapter<TimF1Adapter.TimF1ViewHolder>(){

    inner class TimF1ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgLogo: ImageView = itemView.findViewById(R.id.img_logo_tim)
        val tvNamaTim: TextView = itemView.findViewById(R.id.tv_nama_tim)
        val tvDeskripsiTim: TextView = itemView.findViewById(R.id.tv_deskripsi_singkat)
    }


    override fun onCreateViewHolder(parent: android.view.ViewGroup, viewType: Int): TimF1ViewHolder {
        val view: View = android.view.LayoutInflater.from(parent.context).inflate(R.layout.item_timf1, parent, false)
        return TimF1ViewHolder(view)
    }

    override fun onBindViewHolder(holder: TimF1ViewHolder, position: Int) {
        val tim = listTim[position]
        holder.tvNamaTim.text = tim.namaTim
        holder.tvDeskripsiTim.text = tim.deskripsiPendekTim

        Glide.with(holder.itemView.context)
            .load(tim.logoTim)
            .into(holder.imgLogo)

        holder.itemView.setOnClickListener {
            val intent = Intent(holder.itemView.context, DetailActivity::class.java)
            intent.putExtra("key_tim", tim)
            holder.itemView.context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int {
        return listTim.size
    }



}
