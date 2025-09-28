package com.aselab.scholargo.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.aselab.scholargo.R
import com.aselab.scholargo.objects.Notification

class NotificationAdapter(private val notificationList: List<Notification>, private val context: Context) : RecyclerView.Adapter<NotificationAdapter.MyViewHolder>() {
    class MyViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val titleText: TextView = view.findViewById(R.id.titleText)
        val descText: TextView = view.findViewById(R.id.descriptionText)
        val timeSentText: TextView = view.findViewById(R.id.timeSentText)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_notification, parent, false)
        return NotificationAdapter.MyViewHolder(view)
    }

    override fun getItemCount(): Int {
        return notificationList.size
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        val notificationItem = notificationList[position]

        holder.titleText.text = notificationItem.title
        holder.descText.text = notificationItem.desc
        holder.timeSentText.text = notificationItem.timeSent
    }
}