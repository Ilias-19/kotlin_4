package ru.ilyas.test.android

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import ru.ilyas.test.android.databinding.SecondActivityMainBinding

class SecondActivity: AppCompatActivity() {
    private lateinit var binding: SecondActivityMainBinding


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = SecondActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.button1.setOnClickListener {
            val resultIntent = Intent()
            resultIntent.putExtra("image", 1)
            setResult(Activity.RESULT_OK, resultIntent)
            finish()
        }
        binding.button2.setOnClickListener {
            val resultIntent = Intent()
            resultIntent.putExtra("image", 2)
            setResult(Activity.RESULT_OK, resultIntent)
            finish()
        }
        binding.button3.setOnClickListener {
            val resultIntent = Intent()
            resultIntent.putExtra("image", 3)
            setResult(Activity.RESULT_OK, resultIntent)
            finish()
        }
    }
}