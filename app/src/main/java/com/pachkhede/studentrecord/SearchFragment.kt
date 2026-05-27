package com.pachkhede.studentrecord

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.cardview.widget.CardView
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class SearchFragment : Fragment() {

    private lateinit var etSearchEnroll: TextInputEditText
    private lateinit var btnSearch: MaterialButton

    private lateinit var resultCard: CardView

    private lateinit var tvName: TextView
    private lateinit var tvEnroll: TextView
    private lateinit var tvBranch: TextView
    private lateinit var tvCgpa: TextView

    private lateinit var dbHelper: DBHelper

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val view = inflater.inflate(
            R.layout.fragment_search,
            container,
            false
        )

        dbHelper = DBHelper(requireContext())

        etSearchEnroll = view.findViewById(R.id.etSearchEnroll)
        btnSearch = view.findViewById(R.id.btnSearch)

        resultCard = view.findViewById(R.id.resultCard)

        tvName = view.findViewById(R.id.tvName)
        tvEnroll = view.findViewById(R.id.tvEnroll)
        tvBranch = view.findViewById(R.id.tvBranch)
        tvCgpa = view.findViewById(R.id.tvCgpa)

        btnSearch.setOnClickListener {

            searchStudent()
        }

        return view
    }

    private fun searchStudent() {

        val enrollment = etSearchEnroll
            .text
            .toString()
            .trim()

        if (enrollment.isEmpty()) {

            etSearchEnroll.error =
                "Enter enrollment number"

            return
        }

        val student = dbHelper.searchStudent(enrollment)

        if (student != null) {

            resultCard.visibility = View.VISIBLE

            tvName.text =
                "Name : ${student.name}"

            tvEnroll.text =
                "Enrollment : ${student.enrollment}"

            tvBranch.text =
                "Branch : ${student.branch}"

            tvCgpa.text =
                "CGPA : ${student.cgpa}"

        } else {

            resultCard.visibility = View.GONE

            Toast.makeText(
                requireContext(),
                "Student not found",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}