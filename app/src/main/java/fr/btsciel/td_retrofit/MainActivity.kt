package fr.btsciel.td_retrofit

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import com.bumptech.glide.Glide
import com.example.fragments.models.DataForBinding
import com.example.fragments.models.DataViewModel
import fr.btsciel.td_retrofit.databinding.ActivityMainBinding
import kotlinx.coroutines.launch
import retrofit.Api_Retrofit

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val binding = DataBindingUtil.setContentView<ActivityMainBinding>(this, R.layout.activity_main)
        val dataViewModel = ViewModelProvider(this)[DataViewModel::class.java]
        binding.lifecycleOwner = this
        binding.viewModel = dataViewModel

        lifecycleScope.launch {
            try {
                val response = Api_Retrofit.retrofit.getEtudiants()
                if (response.isSuccessful) {
                    val student = response.body()
                    dataViewModel.updateDataForBinding(DataForBinding(student))
                } else {
                }
            } catch (exception: Exception) {
            }
        }
    }

}