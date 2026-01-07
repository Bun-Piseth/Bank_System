package com.example.bank_system
import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class TransferFundsActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: TransactionAdapter
    private val transactionList = mutableListOf<Transaction>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_amount)

        recyclerView = findViewById(R.id.rvTransactions)
        recyclerView.layoutManager = LinearLayoutManager(this)

        adapter = TransactionAdapter(transactionList)
        recyclerView.adapter = adapter

        // Example existing transaction
        transactionList.add(
            Transaction(
                "Transfer to Amanda",
                "20 Apr 2024",
                "-$500.00"
            )
        )
        adapter.notifyDataSetChanged()

        // Open AmountActivity (example button)
        findViewById<android.widget.Button>(R.id.btnContinue).setOnClickListener {
            val intent = Intent(this, AmountActivity::class.java)
            startActivityForResult(intent, 100)
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == 100 && resultCode == Activity.RESULT_OK && data != null) {
            val type = data.getStringExtra("type") ?: return
            val date = data.getStringExtra("date") ?: return
            val amount = data.getStringExtra("amount") ?: return

            transactionList.add(Transaction(type, date, amount))
            adapter.notifyItemInserted(transactionList.size - 1)
        }
    }
}
