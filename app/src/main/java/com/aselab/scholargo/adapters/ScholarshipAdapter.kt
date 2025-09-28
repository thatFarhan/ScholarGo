package com.aselab.scholargo.adapters

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.aselab.scholargo.R
import com.aselab.scholargo.activities.ViewScholarshipDetailActivity
import com.aselab.scholargo.objects.Scholarship
import com.google.android.material.button.MaterialButton

class ScholarshipAdapter(private val scholarshipList: List<Scholarship>, private val context: Context) : RecyclerView.Adapter<ScholarshipAdapter.MyViewHolder>() {

    class MyViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val scholarshipText: TextView = view.findViewById(R.id.scholarshipText)
        val providerText: TextView = view.findViewById(R.id.providerText)
        val deadlineText: TextView = view.findViewById(R.id.deadlineText)
        val bookmarkBtn: ImageView = view.findViewById(R.id.bookmarkBtn)
        val detailBtn: MaterialButton = view.findViewById(R.id.detailBtn)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_scholarship, parent, false)
        return MyViewHolder(view)
    }

    override fun getItemCount(): Int {
        return scholarshipList.size
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        val scholarshipItem = scholarshipList[position]

        holder.scholarshipText.text = scholarshipItem.name
        holder.providerText.text = scholarshipItem.provider
        holder.deadlineText.text = scholarshipItem.deadline

        holder.detailBtn.setOnClickListener {
            holder.itemView.context.startActivity(Intent(context, ViewScholarshipDetailActivity::class.java).apply{
                putExtra("NAME", scholarshipItem.name)
            })
        }

        if (scholarshipItem.bookmarked){
            holder.bookmarkBtn.setImageResource(R.drawable.baseline_bookmark)
        } else {
            holder.bookmarkBtn.setImageResource(R.drawable.outline_bookmark_border)
        }

        holder.bookmarkBtn.setOnClickListener{
            if (scholarshipItem.bookmarked){
                holder.bookmarkBtn.setImageResource(R.drawable.outline_bookmark_border)
            } else {
                holder.bookmarkBtn.setImageResource(R.drawable.baseline_bookmark)
            }
            scholarshipItem.bookmarked = !scholarshipItem.bookmarked;
        }
    }
}