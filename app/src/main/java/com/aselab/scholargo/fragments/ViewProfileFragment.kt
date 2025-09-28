package com.aselab.scholargo.fragments

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.RelativeLayout
import androidx.fragment.app.Fragment
import com.aselab.scholargo.R
import com.aselab.scholargo.activities.HistoryActivity
import com.aselab.scholargo.activities.MyAccountActivity
import com.aselab.scholargo.activities.NotificationActivity

class ViewProfileFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_view_profile, container, false)

        val historyBox: RelativeLayout = view.findViewById(R.id.historyBox)
        val notificationBox: RelativeLayout = view.findViewById(R.id.notificationBox)
        val myAccountBox: RelativeLayout = view.findViewById(R.id.myAccountBox)

        historyBox.setOnClickListener{
            startActivity(Intent(activity, HistoryActivity::class.java))
        }

        notificationBox.setOnClickListener{
            startActivity(Intent(activity, NotificationActivity::class.java))
        }

        myAccountBox.setOnClickListener{
            startActivity(Intent(activity, MyAccountActivity::class.java))
        }

        return view
    }
}