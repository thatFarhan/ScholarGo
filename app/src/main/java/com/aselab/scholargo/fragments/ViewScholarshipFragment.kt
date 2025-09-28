package com.aselab.scholargo.fragments

import android.animation.ArgbEvaluator
import android.content.Intent
import android.content.res.ColorStateList
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.aselab.scholargo.R
import com.aselab.scholargo.activities.NotificationActivity
import com.aselab.scholargo.adapters.ScholarshipAdapter
import com.aselab.scholargo.objects.Scholarship
import com.google.android.material.appbar.AppBarLayout
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputLayout

class ViewScholarshipFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_view_scholarship, container, false)

        val recyclerView: RecyclerView = view.findViewById(R.id.recyclerView)
        val appBar: AppBarLayout = view.findViewById(R.id.appBar)
        val searchBox: TextInputLayout = view.findViewById(R.id.searchBox)
        val notificationBtn: ImageView = view.findViewById(R.id.notificationBtn)

        //Transition the appbar background to opaque when the user scrolls down
        appBar.addOnOffsetChangedListener(AppBarLayout.OnOffsetChangedListener{ appBar, verticalOffset ->
            val primary = ContextCompat.getColor(requireContext(), R.color.primaryBtn)
            val transparent = ContextCompat.getColor(requireContext(), android.R.color.transparent)
            val evaluator = ArgbEvaluator()

            appBar.addOnOffsetChangedListener(AppBarLayout.OnOffsetChangedListener { appBar, verticalOffset ->
                val progress = (-verticalOffset / appBar.totalScrollRange.toFloat()).coerceIn(0f, 1f)
                val color = evaluator.evaluate(progress, transparent, primary) as Int
                appBar.backgroundTintList = ColorStateList.valueOf(color)
            })
        })

        //open filter
        searchBox.setEndIconOnClickListener{
            showBottomSheetDialog()
        }

        notificationBtn.setOnClickListener{
            startActivity(Intent(activity, NotificationActivity::class.java))
        }

        //sample data
        val scholarshipList: MutableList<Scholarship> = ArrayList()
        scholarshipList.add(
            Scholarship(
                "Beasiswa Unggulan Kemendikbud",
                "Kementerian Pendidikan dan Kebudayaan",
                true,
                "30 Sep 2025"
            )
        )
        scholarshipList.add(
            Scholarship(
                "Program Beasiswa Yayasan Pendidikan",
                "Yayasan Cendekia Nusantara",
                false,
                "15 Okt 2025"
            )
        )
        scholarshipList.add(
            Scholarship(
                "Beasiswa Penuh Sarjana Internasional",
                "Universitas Global Jaya",
                false,
                "1 Nov 2025"
            )
        )

        recyclerView.layoutManager = LinearLayoutManager(activity)

        val adapter = ScholarshipAdapter(scholarshipList, requireContext())
        recyclerView.adapter = adapter


        return view
    }

    private fun showBottomSheetDialog() {
        val dialog = BottomSheetDialog(requireContext())
        val view = layoutInflater.inflate(R.layout.sheet_filter_scholarship, null)

        val applyBtn: MaterialButton = view.findViewById(R.id.applyBtn)
        applyBtn.setOnClickListener {
            dialog.dismiss()
        }

        dialog.setContentView(view)
        dialog.show()
    }
}