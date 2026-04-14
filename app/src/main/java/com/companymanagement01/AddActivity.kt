package com.companymanagement01

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Toast
import kotlinx.android.synthetic.main.activity_add.*

class AddActivity : AppCompatActivity() {

    lateinit var db: EmployeeDatabase
    lateinit var e: EmployeeModel
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add)
    }

    fun add(view: View){
        val name = empName.text.toString()
        val salary = empSalary.text.toString().toDoubleOrNull()
        val hours = overTime.text.toString().toDoubleOrNull()
        val fee = hourSalary.text.toString().toDoubleOrNull()
        if (name.isBlank() || salary == null || hours == null || fee == null){
            Toast.makeText(this, "تأكد من أن جميع الحقول مدخلة بالشكل الحيح!", Toast.LENGTH_SHORT).show()
        }
        else{
            db = EmployeeDatabase(this)
            e = EmployeeModel(null, name, salary, hours, fee)
            db.addEmp(e)

            Toast.makeText(this, "تمت الإضافة بنجاح", Toast.LENGTH_SHORT).show()
        }
        empName.text.clear()
        empSalary.text.clear()
        overTime.text.clear()
        hourSalary.text.clear()
    }

    fun backMain(view: View){
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }
}