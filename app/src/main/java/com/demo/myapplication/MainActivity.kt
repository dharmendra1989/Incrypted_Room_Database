package com.demo.myapplication

import android.os.Bundle
import android.util.Log
import android.widget.TextView
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.demo.myapplication.viewModel.UserViewModel
import dagger.hilt.android.AndroidEntryPoint
import dagger.hilt.android.HiltAndroidApp
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {
    private val userViewModel: UserViewModel by viewModels()
    private val tvText: TextView by lazy { findViewById(R.id.tvText) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        userViewModel.addUser("Dharmendra", "test@gmail.com")

        lifecycleScope.launch {
            userViewModel.users.collect { list ->
                Log.d("SecureDB", "Users = $list")
                tvText.text = list.toString()
            }
        }
    }
}