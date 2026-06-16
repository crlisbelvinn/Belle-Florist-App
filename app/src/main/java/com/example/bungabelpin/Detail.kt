package com.example.bungabelpin

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.ShareActionProvider
import androidx.core.view.MenuItemCompat

class Detail : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val receivedData: Flower? = intent.getParcelableExtra("DATA")

        if (receivedData != null) {
            val imgDetail: ImageView = findViewById(R.id.detail_flowers)
            val tvName: TextView = findViewById(R.id.flower_name)
            val tvDescription: TextView = findViewById(R.id.flower_desc)
            val tvLatin: TextView = findViewById(R.id.latin_flower)
            val tvAdd: TextView = findViewById(R.id.flower_add)

            imgDetail.setImageResource(receivedData.photo)
            tvName.text = receivedData.name
            tvDescription.text = receivedData.description
            tvLatin.text = receivedData.latin
            tvAdd.text = receivedData.add
        }
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menudetail, menu)
        val shareItem = menu.findItem(R.id.action_share)
        val shareActionProvider = MenuItemCompat.getActionProvider(shareItem) as ShareActionProvider
        shareActionProvider.setShareIntent(createShareIntent())
        return true
    }

    private fun createShareIntent(): Intent {
        val receivedData: Flower? = intent.getParcelableExtra("DATA")
        val shareIntent = Intent(Intent.ACTION_SEND)
        shareIntent.type = "text/plain"
        shareIntent.putExtra(Intent.EXTRA_SUBJECT, "Detail Flower")
        val shareMessage = "Nama: ${receivedData?.name}\nDeskripsi: ${receivedData?.description}"
        shareIntent.putExtra(Intent.EXTRA_TEXT, shareMessage)
        return shareIntent
    }
}
