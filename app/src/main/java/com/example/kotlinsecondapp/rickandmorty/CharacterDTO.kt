package com.example.kotlinsecondapp.rickandmorty

import android.os.Parcelable
import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize

@Parcelize
data class CharacterDTO(
    @Expose val id: String? = null,
    @Expose val name: String? = null,
    @Expose val species: String? = null,
    @SerializedName("image") val imageUrl: String?
) : Parcelable
