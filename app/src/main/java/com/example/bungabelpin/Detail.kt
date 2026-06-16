package com.example.bungabelpin

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.card.MaterialCardView

class Detail : AppCompatActivity() {

    private var isExpanded = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val receivedData: Flower? = intent.getParcelableExtra("DATA")

        val imgDetail: ImageView = findViewById(R.id.detail_flowers)
        val tvName: TextView = findViewById(R.id.flower_name)
        val tvDescription: TextView = findViewById(R.id.flower_desc)
        val btnAddToCart: MaterialCardView = findViewById(R.id.btn_add_to_cart)
        val btnBack: ImageView = findViewById(R.id.btn_back)
        val btnShare: ImageView = findViewById(R.id.btn_share)
        val rvOtherFlowers: RecyclerView = findViewById(R.id.rv_other_flowers)

        btnBack.setOnClickListener {
            finish()
        }

        btnShare.setOnClickListener {
            if (receivedData != null) {
                val shareIntent = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_SUBJECT, receivedData.name)
                    putExtra(Intent.EXTRA_TEXT, "Check out ${receivedData.name} at Belle Florist!\n\n${receivedData.description}")
                }
                startActivity(Intent.createChooser(shareIntent, "Share via"))
            }
        }

        if (receivedData != null) {
            imgDetail.setImageResource(receivedData.photo)
            tvName.text = receivedData.name
            tvDescription.text = receivedData.description

            // Add "See more" text logic
            val originalText = receivedData.description
            tvDescription.maxLines = 2
            tvDescription.setOnClickListener {
                if (isExpanded) {
                    tvDescription.maxLines = 2
                    isExpanded = false
                } else {
                    tvDescription.maxLines = Integer.MAX_VALUE
                    isExpanded = true
                }
            }

            btnAddToCart.setOnClickListener {
                CartManager.addItem(receivedData)
                Toast.makeText(this, "Added to cart", Toast.LENGTH_SHORT).show()
            }
        }

        // Setup other interesting things
        val otherFlowers = getListFlowers()
        // remove current flower if needed, but simple list is fine
        rvOtherFlowers.layoutManager = GridLayoutManager(this, 2)
        val adapter = ListOtherFlowerAdapter(otherFlowers)
        rvOtherFlowers.adapter = adapter
        
        adapter.setOnItemClickCallback(object : ListOtherFlowerAdapter.OnItemClickCallback {
            override fun onItemClicked(data: Flower) {
                val intent = Intent(this@Detail, Detail::class.java)
                intent.putExtra("DATA", data)
                startActivity(intent)
            }
        })

        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        bottomNav.menu.setGroupCheckable(0, false, true) // Uncheck items in detail page by default if needed
        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    startActivity(Intent(this, MainActivity::class.java))
                    finishAffinity()
                    true
                }
                R.id.nav_favorite -> {
                    startActivity(Intent(this, FavoriteActivity::class.java))
                    true
                }
                R.id.nav_cart -> {
                    startActivity(Intent(this, CartActivity::class.java))
                    true
                }
                R.id.nav_profile -> true
                else -> false
            }
        }
    }

    private fun getListFlowers(): ArrayList<Flower> {
        val dataName = resources.getStringArray(R.array.data_name)
        val dataDescription = resources.getStringArray(R.array.data_description)
        val dataPhoto = resources.obtainTypedArray(R.array.data_photo)
        val dataLatin = resources.getStringArray(R.array.data_latin)
        val dataAdd = resources.getStringArray(R.array.data_add)
        val dataCategory = resources.getStringArray(R.array.data_category)
        val listFlower = ArrayList<Flower>()
        for (i in dataName.indices) {
            val flower = Flower(
                dataName[i],
                dataDescription[i],
                dataPhoto.getResourceId(i, -1),
                dataLatin[i],
                dataAdd[i],
                dataCategory[i]
            )
            listFlower.add(flower)
        }
        dataPhoto.recycle()
        return listFlower
    }
}
