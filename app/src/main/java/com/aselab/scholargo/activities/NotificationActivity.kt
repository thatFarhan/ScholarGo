package com.aselab.scholargo.activities

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.aselab.scholargo.R
import com.aselab.scholargo.adapters.NotificationAdapter
import com.aselab.scholargo.objects.Notification

class NotificationActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_notification)

        val backBtn: ImageView = findViewById(R.id.backBtn)
        val recyclerView: RecyclerView = findViewById(R.id.recyclerView)

        backBtn.setOnClickListener{
            finish()
        }

        //sample data
        val notificationList: MutableList<Notification> = ArrayList()
        notificationList.add(
            Notification(
                "Beasiswa Unggulan",
                "Pendaftaran Beasiswa Unggulan akan berakhir 3 hari lagi. Pastikan semua dokumen sudah lengkap.",
                "2 jam yang lalu"
            )
        )
        notificationList.add(
            Notification(
                "Beasiswa Internasional",
                "Beasiswa Erasmus+ untuk studi di Eropa kini dibuka. Cek detailnya sekarang!",
                "2 hari yang lalu"
            )
        )
        notificationList.add(
            Notification(
                "Beasiswa XYZ",
                "Batas akhir pengajuan proposal proyek Beasiswa XYZ telah diperpanjang hingga akhir bulan.",
                "5 hari yang lalu"
            )
        )
        notificationList.add(
            Notification(
                "Informasi Beasiswa Baru",
                "Beasiswa Riset untuk program magister di bidang teknologi telah ditambahkan. Segera lihat!",
                "1 minggu yang lalu"
            )
        )

        recyclerView.layoutManager = LinearLayoutManager(this)

        val adapter = NotificationAdapter(notificationList, this)
        recyclerView.adapter = adapter
    }
}