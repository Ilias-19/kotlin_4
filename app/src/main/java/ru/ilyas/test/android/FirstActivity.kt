package ru.ilyas.test.android

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.ActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import ru.ilyas.test.android.databinding.FirstActivityMainBinding


class FirstActivity : AppCompatActivity() {

    private var imageNumber: Int? = 1
    private val startForResult = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) {
        result: ActivityResult -> if (result.resultCode == Activity.RESULT_OK) {
            val intent = result.data
            val returnedData = intent?.getIntExtra("image", 1)
            imageNumber = returnedData
            setImage(imageNumber)
        }
    }

    private fun setImage(imageNumber: Int?) {
        when (imageNumber) {
            1 -> binding.img.setImageResource(R.drawable.one)
            2 -> binding.img.setImageResource(R.drawable.two)
            3 -> binding.img.setImageResource(R.drawable.three)
            else -> binding.img.setImageResource(R.drawable.one)
        }
    }

    private lateinit var binding: FirstActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = FirstActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setImage(imageNumber)
        binding.switchActivityButton.setOnClickListener {
            val intent = Intent(this, SecondActivity::class.java)
            startForResult.launch(intent)
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putInt("image", imageNumber ?: 1)
        super.onSaveInstanceState(outState)
    }

    override fun onRestoreInstanceState(savedInstanceState: Bundle) {
        super.onRestoreInstanceState(savedInstanceState)

        imageNumber = savedInstanceState.getInt("image")
        setImage(imageNumber)
    }
}