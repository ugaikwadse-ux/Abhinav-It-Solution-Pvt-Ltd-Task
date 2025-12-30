package com.quicksoft.aispltask.db

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.quicksoft.aispltask.model

class MemberDbHelper(context: Context) :
    SQLiteOpenHelper(context, "members.db", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE members (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                mobile TEXT,
                name TEXT,
                role TEXT,
                subscription_fee TEXT,
                deposit_amount TEXT,
                loan_amount TEXT,
                gender TEXT,
                dob TEXT,
                joining_date TEXT,
                marital_status TEXT,
                marriage_date TEXT,
                caste TEXT,
                religion TEXT,
                category TEXT,
                aadhar TEXT
            )
            """.trimIndent()
        )
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS members")
        onCreate(db)
    }


    fun insertMember(member: model): Long {
        val db = writableDatabase
        val cv = ContentValues().apply {
            put("mobile", member.mobile)
            put("name", member.name)
            put("role", member.role)
            put("subscription_fee", member.subscriptionFee)
            put("deposit_amount", member.depositAmount)
            put("loan_amount", member.loanAmount)
            put("gender", member.gender)
            put("dob", member.dob)
            put("joining_date", member.joiningDate)
            put("marital_status", member.maritalStatus)
            put("marriage_date", member.marriageDate)
            put("caste", member.caste)
            put("religion", member.religion)
            put("category", member.category)
            put("aadhar", member.aadhar)
        }
        return db.insert("members", null, cv)
    }

    fun getMemberList(): List<model> {
        val list = mutableListOf<model>()
        val db = readableDatabase

        val cursor = db.rawQuery(
            "SELECT * FROM members ORDER BY id DESC",
            null
        )

        while (cursor.moveToNext()) {
            list.add(
                model(
                    id = cursor.getLong(0),
                    name = cursor.getString(1),
                    mobile = cursor.getString(2),
                    role = cursor.getString(3),
                    subscriptionFee = cursor.getString(4),
                    depositAmount = cursor.getString(5),
                    loanAmount = cursor.getString(6),
                    gender = cursor.getString(7),
                    dob = cursor.getString(8),
                    joiningDate = cursor.getString(9),
                    maritalStatus = cursor.getString(10),
                    marriageDate = cursor.getString(11),
                    caste = cursor.getString(12),
                    religion = cursor.getString(13),
                    category = cursor.getString(14),
                    aadhar = cursor.getString(15)
                )
            )
        }
        cursor.close()
        return list
    }
}
