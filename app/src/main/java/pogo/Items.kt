package pogo

import com.google.gson.annotations.SerializedName

data class Items(

	@field:SerializedName("etudiants")
	val etudiants: List<Item?>? = null
)