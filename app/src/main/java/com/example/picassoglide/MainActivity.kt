package com.example.picassoglide

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.picassoglide.databinding.ActivityMainBinding
import com.squareup.picasso.Picasso
import java.util.UUID

class MainActivity : AppCompatActivity() {
    lateinit var binding: ActivityMainBinding
    private var imageUrl = "https://picsum.photos/250"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)

        val imageView = binding.imageView



        binding.laodByGlideBTN.setOnClickListener {

            val imageUrlWithCacheBust = "$imageUrl?cacheBust=${UUID.randomUUID()}"
            Glide.with(this).load(imageUrlWithCacheBust).error(R.drawable.ic_launcher_foreground)
                .into(imageView)

            Toast.makeText(this, "Image Loaded from Glide successfully...", Toast.LENGTH_SHORT)
                .show()

        }

        binding.laodByPicassoBTN.setOnClickListener {
            val imageUrlWithCacheBust = "$imageUrl?cacheBust=${UUID.randomUUID()}"

            Picasso.get().load(imageUrlWithCacheBust).error(R.drawable.ic_launcher_foreground)
                .into(imageView)
            Toast.makeText(this, "Image Loaded from Picasso successfully...", Toast.LENGTH_SHORT)
                .show()
        }


    }


}


