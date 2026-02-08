package com.example.myformulaoneteam

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import java.util.ArrayList
import android.graphics.drawable.ColorDrawable
import android.graphics.Color

class MainActivity : AppCompatActivity() {

    private lateinit var rvTimF1: RecyclerView


    private lateinit var list: ArrayList<TimF1>

    private val fotoPembalap1IdArray = intArrayOf(
        R.drawable.russel,
        R.drawable.verstaappen2,
        R.drawable.leclerc,
        R.drawable.norris,
        R.drawable.gasly,
        R.drawable.stroll2,
        R.drawable.albon,
        R.drawable.lawson,
        R.drawable.ocon,
        R.drawable.hulkenberg,
    )

    private val fotoPembalap2IdArray = intArrayOf(
        R.drawable.antonelli,
        R.drawable.tsunoda,
        R.drawable.hamilton,
        R.drawable.piastri,
        R.drawable.colapinto,
        R.drawable.alonso,
        R.drawable.sainz,
        R.drawable.hadjar,
        R.drawable.bearman,
        R.drawable.bortoleto,
    )

    private fun getListTimF1(): ArrayList<TimF1>{
        val list = ArrayList<TimF1>()

        val namaTim = resources.getStringArray(R.array.F1_teams)
        val deskripsiPendekTim = resources.getStringArray(R.array.F1team_miniDesc)
        val deskripsiPanjangTim = resources.getStringArray(R.array.F1team_longDesc)
        val logoTim = resources.getStringArray(R.array.F1team_photo)

        for (i in namaTim.indices){
            val tim = TimF1(
                namaTim[i],
                deskripsiPendekTim[i],
                deskripsiPanjangTim[i],
                logoTim[i],
                resources.getStringArray(R.array.Driver1)[i],
                resources.getStringArray(R.array.Driver2)[i],
                fotoPembalap1IdArray[i],
                fotoPembalap2IdArray[i]
            )

            list.add(tim)
        }
        return list
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)



        list = ArrayList()

        list.addAll(getListTimF1())

        rvTimF1 = findViewById(R.id.rv_tim_f1)
        rvTimF1.setHasFixedSize(true)

        supportActionBar?.title = "F1 Teams 2025"

        showRecyclerList()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun showRecyclerList() {
        rvTimF1.layoutManager = LinearLayoutManager(this)
        val timF1Adapter = TimF1Adapter(list)
        rvTimF1.adapter = timF1Adapter
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return super.onCreateOptionsMenu(menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId){
            R.id.action_list -> {
                showRecyclerList()
            }
            R.id.action_grid -> {
                showRecyclerGrid()
            }
        }
        if (item.itemId == R.id.about_page) {
            val intent = Intent(this, AboutActivity::class.java)
            startActivity(intent)
        }


        return super.onOptionsItemSelected(item)
    }

    private fun showRecyclerGrid() {
        rvTimF1.layoutManager = GridLayoutManager(this, 2)
        val timF1Adapter = TimF1Adapter(list)
        rvTimF1.adapter = timF1Adapter
    }
}