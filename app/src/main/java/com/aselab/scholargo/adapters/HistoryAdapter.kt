package com.aselab.scholargo.adapters

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import com.aselab.scholargo.R
import com.aselab.scholargo.activities.ViewScholarshipDetailActivity
import com.aselab.scholargo.objects.History
import com.aselab.scholargo.objects.Scholarship
import com.google.android.material.button.MaterialButton

class HistoryAdapter(private val historyList: List<History>, private val context: Context) : RecyclerView.Adapter<HistoryAdapter.MyViewHolder>() {
    class MyViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val historyText: TextView = view.findViewById(R.id.scholarshipText)
        val providerText: TextView = view.findViewById(R.id.providerText)
        val viewTimeText: TextView = view.findViewById(R.id.viewTimeText)
        val cardView: CardView = view.findViewById(R.id.cardView)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_history, parent, false)
        return MyViewHolder(view)
    }

    override fun getItemCount(): Int {
        return historyList.size
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        val historyItem = historyList[position]

        holder.historyText.text = historyItem.name
        holder.providerText.text = historyItem.provider
        holder.viewTimeText.text = "Dilihat pada " + historyItem.viewTime
        holder.cardView.setOnClickListener{
            holder.itemView.context.startActivity(Intent(context, ViewScholarshipDetailActivity::class.java).apply{
                putExtra("NAME", historyItem.name)
            })
        }
    }
}