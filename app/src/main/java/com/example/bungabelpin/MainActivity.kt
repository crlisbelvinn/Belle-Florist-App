package com.example.bungabelpin

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {
    private lateinit var rvFlowers: RecyclerView
    private val list = ArrayList<Flower>()
    private lateinit var fullList: ArrayList<Flower>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        rvFlowers = findViewById(R.id.rv_flowers)
        rvFlowers.setHasFixedSize(true)

        fullList = getListFlowers()
        list.addAll(fullList)
        showRecyclerList()

        // Bottom Navigation
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        bottomNav.selectedItemId = R.id.nav_home
        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> true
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

        /// Category Filter
        val catAll = findViewById<CardView>(R.id.cat_all)
        val catFlowers = findViewById<CardView>(R.id.cat_flowers)
        val catGift = findViewById<CardView>(R.id.cat_gift)

        // Default: All is active
        val defaultBgColor = mapOf(
            catAll to "#FADAD4",
            catFlowers to "#A8B490",
            catGift to "#FADAD4"
        )

        fun setActiveCategory(active: CardView) {
            listOf(catAll, catFlowers, catGift).forEach {
                it.setCardBackgroundColor(android.graphics.Color.parseColor(defaultBgColor[it]))
            }
            active.setCardBackgroundColor(android.graphics.Color.parseColor("#7B8C5A"))
        }

        catAll.setOnClickListener {
            setActiveCategory(catAll)
            updateList(fullList)
        }
        catFlowers.setOnClickListener {
            setActiveCategory(catFlowers)
            updateList(fullList.filter { it.category == "flower" })
        }
        catGift.setOnClickListener {
            setActiveCategory(catGift)
            updateList(fullList.filter { it.category == "gift" })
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

    private fun showRecyclerList() {
        rvFlowers.layoutManager = LinearLayoutManager(this)
        val listFlowerAdapter = ListFlowerAdapter(list)
        rvFlowers.adapter = listFlowerAdapter

        listFlowerAdapter.setOnItemClickCallback(object : ListFlowerAdapter.OnItemClickCallback {
            override fun onItemClicked(position: Int) {
                val clickedFlower = list[position]
                val intentDetail = Intent(this@MainActivity, Detail::class.java)
                intentDetail.putExtra("DATA", clickedFlower)
                startActivity(intentDetail)
            }
        })
    }

    private fun updateList(newList: List<Flower>) {
        list.clear()
        list.addAll(newList)
        rvFlowers.adapter?.notifyDataSetChanged()
    }
}