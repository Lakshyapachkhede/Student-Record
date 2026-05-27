package com.pachkhede.studentrecord

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import com.google.android.material.textfield.TextInputEditText

class FormFragment : Fragment() {

    private lateinit var spinner: Spinner

    private lateinit var etName: TextInputEditText
    private lateinit var etEnroll: TextInputEditText
    private lateinit var etCgpa: TextInputEditText

    private lateinit var btnSave: Button

    private lateinit var dbHelper: DBHelper

    private var selectedBranch = "CSE"

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val view = inflater.inflate(
            R.layout.fragment_form,
            container,
            false
        )

        dbHelper = DBHelper(requireContext())

        spinner = view.findViewById(R.id.spinnerBranch)

        etName = view.findViewById(R.id.etName)
        etEnroll = view.findViewById(R.id.etEnroll)
        etCgpa = view.findViewById(R.id.etCgpa)

        btnSave = view.findViewById(R.id.btnSave)

        setupSpinner()

        btnSave.setOnClickListener {

            saveStudent()
        }

        return view
    }

    private fun setupSpinner() {

        val items = listOf(
            "CSE",
            "MECH",
            "CHEM",
            "CIVIL",
            "ELECT",
            "AUTO"
        )

        val adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_item,
            items
        )

        adapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )

        spinner.adapter = adapter

        spinner.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {

                override fun onItemSelected(
                    parent: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long
                ) {

                    selectedBranch = items[position]
                }

                override fun onNothingSelected(
                    parent: AdapterView<*>?
                ) {
                }
            }
    }

    private fun saveStudent() {

        val name = etName.text.toString().trim()
        val enroll = etEnroll.text.toString().trim()
        val cgpaText = etCgpa.text.toString().trim()

        // Validation

        if (name.isEmpty()) {

            etName.error = "Enter student name"
            return
        }

        if (enroll.isEmpty()) {

            etEnroll.error = "Enter enrollment number"
            return
        }

        if (cgpaText.isEmpty()) {

            etCgpa.error = "Enter CGPA"
            return
        }

        val cgpa = cgpaText.toDoubleOrNull()

        if (cgpa == null) {

            etCgpa.error = "Invalid CGPA"
            return
        }

        if (cgpa < 0 || cgpa > 10) {

            etCgpa.error = "CGPA must be between 0 and 10"
            return
        }

        val student = Student(
            name,
            enroll,
            selectedBranch,
            cgpa
        )

        val success = dbHelper.insertStudent(student)

        if (success) {

            Toast.makeText(
                requireContext(),
                "Student Saved",
                Toast.LENGTH_SHORT
            ).show()

            clearFields()

        } else {

            Toast.makeText(
                requireContext(),
                "Enrollment already exists",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    private fun clearFields() {

        etName.text?.clear()
        etEnroll.text?.clear()
        etCgpa.text?.clear()

        spinner.setSelection(0)
    }
}