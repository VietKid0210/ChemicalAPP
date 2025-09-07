package com.example.chemcalc

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val spinnerChemical = findViewById<Spinner>(R.id.spinnerChemical)
        val edtSolution = findViewById<EditText>(R.id.edtSolution)
        val edtTank = findViewById<EditText>(R.id.edtTank)
        val btnCalculate = findViewById<Button>(R.id.btnCalculate)
        val txtResult = findViewById<TextView>(R.id.txtResult)

        // Danh sách hóa chất mẫu
        val chemicals = listOf("HCl", "NaCl", "CuSO4", "NaOH")
        spinnerChemical.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            chemicals
        )

        btnCalculate.setOnClickListener {
            val solutionLiters = edtSolution.text.toString().toDoubleOrNull()
            val tankLiters = edtTank.text.toString().toDoubleOrNull()

            if (solutionLiters != null && tankLiters != null && tankLiters > 0) {
                val concentration = (solutionLiters / tankLiters) * 100
                val chemical = spinnerChemical.selectedItem.toString()
                txtResult.text = "Nồng độ $chemical = %.2f %%".format(concentration)
            } else {
                Toast.makeText(this, "Vui lòng nhập số liệu hợp lệ!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
