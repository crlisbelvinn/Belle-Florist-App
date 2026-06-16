package com.example.bungabelpin

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomnavigation.BottomNavigationView

class CartActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)

        val rvCartItems = findViewById<RecyclerView>(R.id.rv_cart_items)
        val tvEmptyCart = findViewById<TextView>(R.id.tv_empty_cart)

        val cartItems = CartManager.items
        if (cartItems.isEmpty()) {
            tvEmptyCart.visibility = View.VISIBLE
            rvCartItems.visibility = View.GONE
        } else {
            tvEmptyCart.visibility = View.GONE
            rvCartItems.visibility = View.VISIBLE
            rvCartItems.layoutManager = LinearLayoutManager(this)
            val adapter = ListFlowerAdapter(ArrayList(cartItems))
            rvCartItems.adapter = adapter
            
            adapter.setOnItemClickCallback(object : ListFlowerAdapter.OnItemClickCallback {
                override fun onItemClicked(position: Int) {
                    val clickedFlower = cartItems[position]
                    val intentDetail = Intent(this@CartActivity, Detail::class.java)
                    intentDetail.putExtra("DATA", clickedFlower)
                    startActivity(intentDetail)
                }
            })
        }

        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        bottomNav.selectedItemId = R.id.nav_cart
        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    startActivity(Intent(this, MainActivity::class.java))
                    finishAffinity()
                    true
                }
                R.id.nav_favorite -> {
                    startActivity(Intent(this, FavoriteActivity::class.java))
                    finish()
                    true
                }
                R.id.nav_cart -> true
                R.id.nav_profile -> true
                else -> false
            }
        }
    }
}
