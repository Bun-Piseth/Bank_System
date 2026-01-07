package com.example.bank_system

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import java.text.SimpleDateFormat
import java.util.*

class AmountActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_amount)

        val etRecipient = findViewById<EditText>(R.id.etRecipient)
        val etAmount = findViewById<EditText>(R.id.etAmount)
        val btnContinue = findViewById<Button>(R.id.btnContinue)

        btnContinue.setOnClickListener {

            val amountValue = etAmount.text.toString()

            if (amountValue.isNotEmpty()) {
                val intent = Intent()
                intent.putExtra("type", "Deposit")   // or Withdraw / Transfer
                intent.putExtra("amount", "+$$amountValue")
                intent.putExtra("date", getTodayDate())

                setResult(Activity.RESULT_OK, intent)
                finish()
            }
        }
    }

    private fun getTodayDate(): String {
        val sdf = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
        return sdf.format(Date())
    }
}
