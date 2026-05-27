package com.pachkhede.studentrecord

import android.graphics.Color
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TableLayout
import android.widget.TableRow
import android.widget.TextView

class RecordFragment : Fragment() {

    private lateinit var tableLayout: TableLayout

    private lateinit var dbHelper: DBHelper

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val view = inflater.inflate(
            R.layout.fragment_record,
            container,
            false
        )

        tableLayout = view.findViewById(R.id.tableLayout)

        dbHelper = DBHelper(requireContext())

        loadStudents()

        return view
    }

    private fun loadStudents() {

        if (tableLayout.childCount > 1) {

            tableLayout.removeViews(
                1,
                tableLayout.childCount - 1
            )
        }

        val students = dbHelper.getAllStudents()

        for (student in students) {

            val tableRow = TableRow(requireContext())

            tableRow.setBackgroundColor(Color.WHITE)

            val tvName = createCell(student.name)
            val tvEnroll = createCell(student.enrollment)
            val tvBranch = createCell(student.branch)
            val tvCgpa = createCell(student.cgpa.toString())

            tableRow.addView(tvName)
            tableRow.addView(tvEnroll)
            tableRow.addView(tvBranch)
            tableRow.addView(tvCgpa)

            tableLayout.addView(tableRow)
        }
    }

    private fun createCell(text: String): TextView {

        val textView = TextView(requireContext())

        textView.text = text

        textView.setPadding(24, 24, 24, 24)

        textView.setTextColor(Color.BLACK)

        textView.textSize = 16f

        textView.setBackgroundResource(
            R.drawable.table_cell_bg
        )

        return textView
    }

    override fun onResume() {
        super.onResume()

        loadStudents()
    }

}