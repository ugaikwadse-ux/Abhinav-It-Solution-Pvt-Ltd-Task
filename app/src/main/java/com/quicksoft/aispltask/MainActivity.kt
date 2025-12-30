package com.quicksoft.aispltask

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.appcompat.widget.AppCompatTextView
import androidx.cardview.widget.CardView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.quicksoft.aispltask.db.MemberDbHelper

class MainActivity : AppCompatActivity() {
    private lateinit var addnewbtn: CardView
    private lateinit var list: ArrayList<model>
    private lateinit var adapter: RecentSearchAdapter
    private lateinit var recyclerView: RecyclerView
    private lateinit var memberscountext: AppCompatTextView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        AppCompatDelegate.setDefaultNightMode(
            AppCompatDelegate.MODE_NIGHT_NO
        )
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        list = ArrayList()
        recyclerView = findViewById(R.id.receclerview)

        adapter = RecentSearchAdapter(list, this)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        memberscountext = findViewById(R.id.memberscountext)
        addnewbtn = findViewById(R.id.addnewbtn)
        addnewbtn.setOnClickListener {
            Intent(this, AddMemberDetails::class.java).also {
                startActivity(it)
            }
        }


    }

    private fun loadMembers() {
        val db = MemberDbHelper(this)
        list = db.getMemberList() as ArrayList<model>

        adapter = RecentSearchAdapter(list, this)
        recyclerView.adapter = adapter
        memberscountext.text = list.size.toString()
    }

    override fun onResume() {
        super.onResume()
        loadMembers()
    }
}