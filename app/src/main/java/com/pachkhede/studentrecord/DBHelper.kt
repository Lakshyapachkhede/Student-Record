package com.pachkhede.studentrecord

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DBHelper(context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {

        const val DATABASE_NAME = "StudentDB"
        const val DATABASE_VERSION = 1

        const val TABLE_NAME = "students"

        const val COL_ID = "id"
        const val COL_NAME = "name"
        const val COL_ENROLL = "enrollment"
        const val COL_BRANCH = "branch"
        const val COL_CGPA = "cgpa"
    }

    override fun onCreate(db: SQLiteDatabase?) {

        val query = """
            CREATE TABLE $TABLE_NAME (
                $COL_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COL_NAME TEXT,
                $COL_ENROLL TEXT UNIQUE,
                $COL_BRANCH TEXT,
                $COL_CGPA REAL
            )
        """.trimIndent()

        db?.execSQL(query)
    }

    override fun onUpgrade(
        db: SQLiteDatabase?,
        oldVersion: Int,
        newVersion: Int
    ) {

        db?.execSQL("DROP TABLE IF EXISTS $TABLE_NAME")
        onCreate(db)
    }

    fun insertStudent(student: Student): Boolean {

        val db = writableDatabase

        val values = ContentValues()

        values.put(COL_NAME, student.name)
        values.put(COL_ENROLL, student.enrollment)
        values.put(COL_BRANCH, student.branch)
        values.put(COL_CGPA, student.cgpa)

        val result = db.insert(TABLE_NAME, null, values)

        db.close()

        return result != -1L
    }

    fun getAllStudents(): ArrayList<Student> {

        val studentList = ArrayList<Student>()

        val db = readableDatabase

        val query = "SELECT * FROM $TABLE_NAME"

        val cursor = db.rawQuery(query, null)

        if (cursor.moveToFirst()) {

            do {

                val student = Student(
                    cursor.getString(
                        cursor.getColumnIndexOrThrow(COL_NAME)
                    ),

                    cursor.getString(
                        cursor.getColumnIndexOrThrow(COL_ENROLL)
                    ),

                    cursor.getString(
                        cursor.getColumnIndexOrThrow(COL_BRANCH)
                    ),

                    cursor.getDouble(
                        cursor.getColumnIndexOrThrow(COL_CGPA)
                    )
                )

                studentList.add(student)

            } while (cursor.moveToNext())
        }

        cursor.close()
        db.close()

        return studentList
    }

    fun searchStudent(enrollment: String): Student? {

        val db = readableDatabase

        val query = """
        SELECT * FROM $TABLE_NAME
        WHERE $COL_ENROLL = ?
    """.trimIndent()

        val cursor = db.rawQuery(
            query,
            arrayOf(enrollment)
        )

        var student: Student? = null

        if (cursor.moveToFirst()) {

            student = Student(

                cursor.getString(
                    cursor.getColumnIndexOrThrow(COL_NAME)
                ),

                cursor.getString(
                    cursor.getColumnIndexOrThrow(COL_ENROLL)
                ),

                cursor.getString(
                    cursor.getColumnIndexOrThrow(COL_BRANCH)
                ),

                cursor.getDouble(
                    cursor.getColumnIndexOrThrow(COL_CGPA)
                )
            )
        }

        cursor.close()
        db.close()

        return student
    }

}