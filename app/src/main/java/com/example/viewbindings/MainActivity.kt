package com.example.viewbindings

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.viewbindings.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
        binding.root.setOnClickListener {
            if (binding.checkBox.isChecked){
                // open a new screen
        }else {
            binding.checkBox.buttonTintList=getColorStateList(R.color.black)
                Toast.makeText(this, "please accept the T&C", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
