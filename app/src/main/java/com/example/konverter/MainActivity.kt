package com.example.konverter

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private lateinit var etAmount: EditText
    private lateinit var etUsdRate: EditText
    private lateinit var etEurRate: EditText
    private lateinit var rgSource: RadioGroup
    private lateinit var rgTarget: RadioGroup
    private lateinit var result: TextView
    private val defaultUsdRate = 90.0
    private val defaultEurRate = 98.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        etAmount = findViewById(R.id.chet)
        etUsdRate = findViewById(R.id.usdcen)
        etEurRate = findViewById(R.id.eurcen)
        rgSource = findViewById(R.id.ishodnGroup)
        rgTarget = findViewById(R.id.celevGroup)
        result = findViewById(R.id.nakashdogo)

        val btnConvert: Button = findViewById(R.id.button)

        btnConvert.setOnClickListener {
            convertCurrency()
        }
    }

    private fun convertCurrency() {
        // 1. Считываем сумму
        val amountText = etAmount.text.toString().trim()
        if (amountText.isEmpty()) {
            Toast.makeText(this, "Введите сумму", Toast.LENGTH_SHORT).show()
            return
        }
        val amount = amountText.toDoubleOrNull()
        if (amount == null) {
            Toast.makeText(this, "Некорректная сумма", Toast.LENGTH_SHORT).show()
            return
        }
        val usdRate = etUsdRate.text.toString().toDoubleOrNull() ?: defaultUsdRate
        val eurRate = etEurRate.text.toString().toDoubleOrNull() ?: defaultEurRate

        if (usdRate <= 0 || eurRate <= 0) {
            Toast.makeText(this, "Курс должен быть больше нуля", Toast.LENGTH_SHORT).show()
            return
        }

        val sourceCurrency = ishval()
        val targetCurrency = celval()

        if (sourceCurrency == targetCurrency) {
            result.text = String.format("%.2f %s", amount, targetCurrency)
            return
        }

        val amountInRub = when (sourceCurrency) {
            "RUB" -> amount
            "USD" -> amount * usdRate
            "EUR" -> amount * eurRate
            else  -> amount
        }

        val resultat = when (targetCurrency) {
            "RUB" -> amountInRub
            "USD" -> amountInRub / usdRate
            "EUR" -> amountInRub / eurRate
            else  -> amountInRub
        }

        result.text = String.format("%.2f %s", resultat, targetCurrency)
    }

    private fun ishval(): String {
        return when (findViewById<RadioButton>(rgSource.checkedRadioButtonId)?.text.toString()) {
            "USD" -> "USD"
            "EUR" -> "EUR"
            else  -> "RUB"
        }
    }

    private fun celval(): String {
        return when (findViewById<RadioButton>(rgTarget.checkedRadioButtonId)?.text.toString()) {
            "USD" -> "USD"
            "EUR" -> "EUR"
            else  -> "RUB"
        }
    }
}