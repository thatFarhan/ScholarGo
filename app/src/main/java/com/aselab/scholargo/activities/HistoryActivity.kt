package com.aselab.scholargo.activities

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.aselab.scholargo.R
import com.aselab.scholargo.adapters.HistoryAdapter
import com.aselab.scholargo.objects.History

class HistoryActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_history)

        val backBtn: ImageView = findViewById(R.id.backBtn)
        val recyclerView: RecyclerView = findViewById(R.id.recyclerView)

        backBtn.setOnClickListener{
            finish()
        }

        //sample data
        val historyList: MutableList<History> = ArrayList()
        historyList.add(
            History(
                "Beasiswa Unggulan Kemendikbud",
                "Kementerian Pendidikan dan Kebudayaan",
                "18 Mei 2025"
            )
        )
        historyList.add(
            History(
                "Program Beasiswa Yayasan Pendidikan",
                "Yayasan Cendekia Nusantara",
                "18 Mei 2025"
            )
        )
        historyList.add(
            History(
                "Beasiswa Penuh Sarjana Internasional",
                "Universitas Global Jaya",
                "15 Mei 2025"
            )
        )

        recyclerView.layoutManager = LinearLayoutManager(this)

        val adapter = HistoryAdapter(historyList, this)
        recyclerView.adapter = adapter
    }
}