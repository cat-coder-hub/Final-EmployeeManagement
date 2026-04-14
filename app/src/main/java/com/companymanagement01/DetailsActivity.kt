package com.companymanagement01

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import kotlinx.android.synthetic.main.activity_details.*

class DetailsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_details)

        val id = intent.getIntExtra("id",0).toString()
        val name = intent.getStringExtra("name")
        val hours = intent.getDoubleExtra("hours",0.0).toString()
        val salary = intent.getDoubleExtra("salary",0.0).toString()
        val fee = intent.getDoubleExtra("fee",0.0).toString()

        detailNum.text = id
        detailName.text = name
        detailHour.text = hours
        detailSalary.text = salary
        detailOver.text = fee
    }

    fun backShow(view: View){
        startActivity(Intent(this, ShowActivity::class.java))
        finish()
    }
}