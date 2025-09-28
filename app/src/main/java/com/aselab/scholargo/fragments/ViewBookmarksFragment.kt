package com.aselab.scholargo.fragments

import android.animation.ArgbEvaluator
import android.content.res.ColorStateList
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.aselab.scholargo.R
import com.aselab.scholargo.adapters.ScholarshipAdapter
import com.aselab.scholargo.objects.Scholarship
import com.google.android.material.appbar.AppBarLayout
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputLayout

class ViewBookmarksFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_view_bookmarks, container, false)

        val recyclerView: RecyclerView = view.findViewById(R.id.recyclerView)
        val searchBox: TextInputLayout = view.findViewById(R.id.searchBox)

        searchBox.setEndIconOnClickListener{
            showBottomSheetDialog()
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

        recyclerView.layoutManager = LinearLayoutManager(activity)

        val adapter = ScholarshipAdapter(scholarshipList, requireContext())
        recyclerView.adapter = adapter

        return view
    }

    private fun showBottomSheetDialog() {
        val dialog = BottomSheetDialog(requireContext())
        val view = layoutInflater.inflate(R.layout.sheet_filter_scholarship, null)

        val applyBtn: MaterialButton = view.findViewById(R.id.applyBtn)
        applyBtn.setOnClickListener { dialog.dismiss() }

        dialog.setContentView(view)
        dialog.show()
    }
}