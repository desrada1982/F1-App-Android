package com.example.myformulaoneteam

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import com.bumptech.glide.Glide
import android.graphics.drawable.ColorDrawable
import android.graphics.Color

class DetailActivity : AppCompatActivity() {


    private var dataTim: TimF1? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val isDarkMode = (resources.configuration.uiMode and android.content.res.Configuration.UI_MODE_NIGHT_MASK) ==
                android.content.res.Configuration.UI_MODE_NIGHT_YES

        val windowInsetsController = WindowInsetsControllerCompat(window, window.decorView)
        windowInsetsController.isAppearanceLightStatusBars = !isDarkMode


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        supportActionBar?.setDisplayHomeAsUpEnabled(true)


        dataTim = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getParcelableExtra("key_tim", TimF1::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra<TimF1>("key_tim")
        }


        if (dataTim != null) {

            supportActionBar?.title = dataTim?.namaTim


            val imgLogo: ImageView = findViewById(R.id.img_detail_logo)
            val tvName: TextView = findViewById(R.id.tv_detail_name)
            val tvDesc: TextView = findViewById(R.id.tv_detail_description)
            val imgDriver1: ImageView = findViewById(R.id.img_driver_1)
            val tvDriver1Name: TextView = findViewById(R.id.tv_driver_1_name)
            val imgDriver2: ImageView = findViewById(R.id.img_driver_2)
            val tvDriver2Name: TextView = findViewById(R.id.tv_driver_2_name)


            tvName.text = dataTim?.namaTim
            tvDesc.text = dataTim?.deskripsiPanjangTim //
            tvDriver1Name.text = dataTim?.namaPembalap1
            tvDriver2Name.text = dataTim?.namaPembalap2


            Glide.with(this)
                .load(dataTim?.logoTim)
                .into(imgLogo)


            imgDriver1.setImageResource(dataTim?.fotoPembalap1 ?: 0)
            imgDriver2.setImageResource(dataTim?.fotoPembalap2 ?: 0)
        }
    }


    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_detail, menu)
        return super.onCreateOptionsMenu(menu)
    }


    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_share -> {
                shareTeamInfo()
                true
            }
            android.R.id.home -> {

                onBackPressedDispatcher.onBackPressed()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }


    private fun shareTeamInfo() {
        if (dataTim != null) {
            val shareText = "🏎️ *${dataTim?.namaTim} F1 Team*\n\n" +
                    "${dataTim?.deskripsiPendekTim}\n\n" +
                    "Dilihat melalui Aplikasi MyFormulaOneTeam"

            val sendIntent = Intent().apply {
                action = Intent.ACTION_SEND
                putExtra(Intent.EXTRA_TEXT, shareText)
                type = "text/plain"
            }

            val shareIntent = Intent.createChooser(sendIntent, "Bagikan via:")
            startActivity(shareIntent)
        }
    }
}