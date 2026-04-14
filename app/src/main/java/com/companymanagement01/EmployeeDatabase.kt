package com.companymanagement01

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class EmployeeDatabase(context: Context): SQLiteOpenHelper(context, DB, null, VERSION) {
    override fun onCreate(db: SQLiteDatabase?) {
        db!!.execSQL("create table $TBL($ID integer primary key autoincrement, $NAME text, $SALARY double, $HOURS double, $FEE double);")
    }

    override fun onUpgrade(db: SQLiteDatabase?, p1: Int, p2: Int) {
        db!!.execSQL("drop table if exists $TBL;")
        onCreate(db)
    }

    companion object{
        val ID = "id"
        val NAME = "name"
        val SALARY = "salary"
        val HOURS = "hours"
        val FEE = "fee"

        val DB = "company.db"
        val VERSION = 1
        val TBL = "employee"
    }

    fun addEmp(e: EmployeeModel){
        val db = writableDatabase
        val cv = ContentValues()

        cv.put(ID, e.id)
        cv.put(NAME, e.name)
        cv.put(SALARY, e.salary)
        cv.put(HOURS, e.hours)
        cv.put(FEE, e.fee)

        db.insert(TBL, null, cv)
        db.close()
    }

    fun removeEmp(e: EmployeeModel){
        val db = writableDatabase
        db!!.execSQL("delete from $TBL where $ID = ${e.id};")
        db.close()
    }

    fun showAll() : ArrayList<EmployeeModel>{
        val db = readableDatabase
        val employees = ArrayList<EmployeeModel>()
        val c = db.rawQuery("select * from $TBL;", null)

        if (c.moveToFirst()){
            do{
                val id = c.getInt(c.getColumnIndexOrThrow(ID))
                val name = c.getString(c.getColumnIndexOrThrow(NAME))
                val salary = c.getDouble(c.getColumnIndexOrThrow(SALARY))
                val hours = c.getDouble(c.getColumnIndexOrThrow(HOURS))
                val fee = c.getDouble(c.getColumnIndexOrThrow(FEE))

                val e = EmployeeModel(id, name, salary, hours, fee)
                employees.add(e)
            } while (c.moveToNext())
        }

        db.close()
        c.close()
        return employees
    }

    fun search(e: EmployeeModel) : ArrayList<EmployeeModel>{
        val db = readableDatabase
        val employees = ArrayList<EmployeeModel>()
        val c = db.rawQuery("select * from $TBL where $NAME = \"${e.name}\";", null)

        if (c.moveToFirst()){
            do{
                val id = c.getInt(c.getColumnIndexOrThrow(ID))
                val name = c.getString(c.getColumnIndexOrThrow(NAME))
                val salary = c.getDouble(c.getColumnIndexOrThrow(SALARY))
                val hours = c.getDouble(c.getColumnIndexOrThrow(HOURS))
                val fee = c.getDouble(c.getColumnIndexOrThrow(FEE))

                val e = EmployeeModel(id, name, salary, hours, fee)
                employees.add(e)
            } while (c.moveToNext())
        }

        db.close()
        c.close()
        return employees
    }
}