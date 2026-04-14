package com.companymanagement01

import android.app.AlertDialog
import android.content.Context
import android.content.DialogInterface
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import kotlinx.android.synthetic.main.item.view.*

class CustomEmployee(context: Context, private val employees: ArrayList<EmployeeModel>) :
    ArrayAdapter<EmployeeModel>(context, R.layout.item, employees) {
    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val l = LayoutInflater.from(context)
        val view = l.inflate(R.layout.item, parent, false)
        val db = EmployeeDatabase(context)
        val e = employees[position]

        val sum = (e.salary!! + (e.fee!! * e.hours!!)).toString()
        view.itemName.text = e.name
        view.itemSalary.text = sum

        view.removeBtn.setOnClickListener {
            val b = AlertDialog.Builder(context)
            b.setTitle("تنبيه!")
            b.setMessage("هل أنت متأكد من أنك تريد إزالة الموظف ${e.name} ؟")

            b.setPositiveButton("نعم"){_:DialogInterface, _:Int ->
                db.removeEmp(e)
                employees.removeAt(position)
                notifyDataSetChanged()
            }
            b.setNeutralButton("إلغاء"){_:DialogInterface, _:Int ->

            }

            val dialog = b.create()
            dialog.show()
        }

        view.infoBtn.setOnClickListener {
            val int = Intent(context, DetailsActivity::class.java)
            int.putExtra("id", e.id)
            int.putExtra("name", e.name)
            int.putExtra("salary", e.salary)
            int.putExtra("hours", e.hours)
            int.putExtra("fee", e.fee)
            context.startActivity(int)
        }

        return view
    }
}