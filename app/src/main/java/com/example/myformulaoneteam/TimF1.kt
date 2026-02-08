package com.example.myformulaoneteam

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class TimF1(
    val namaTim: String,
    val deskripsiPendekTim: String,
    val deskripsiPanjangTim: String,
    val logoTim: String,
    val namaPembalap1: String,
    val namaPembalap2: String,
    val fotoPembalap1: Int,
    val fotoPembalap2: Int
) : Parcelable
