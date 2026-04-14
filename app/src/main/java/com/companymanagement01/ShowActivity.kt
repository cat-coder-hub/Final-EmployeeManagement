package com.companymanagement01

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import kotlinx.android.synthetic.main.activity_show.*

class ShowActivity : AppCompatActivity() {

    lateinit var db: EmployeeDatabase
    lateinit var e: EmployeeModel
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_show)

        db = EmployeeDatabase(this)
        data()
    }

    private fun data(){
        val employees = db.showAll()
        val adp = CustomEmployee(this, employees)
        empGv.adapter = adp
    }

    fun search(view: View){
        val name = searchIn.text.toString()
        e = EmployeeModel(null, name, null, null, null)
        val employees = if (name.isBlank()) db.showAll() else db.search(e)
        val adp = CustomEmployee(this, employees)
        empGv.adapter = adp
    }

    fun back(view: View){
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }
}