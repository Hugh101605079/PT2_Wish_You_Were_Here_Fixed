package com.hugh101605079.pt2_wishyouwerehere

import android.os.Parcel
import android.os.Parcelable

/**
 * Data model representing a travel location.
 * Implements Parcelable manually for efficient data transfer between Activities via Intents.
 *
 * @property name The name of the location
 * @property cityStateCountry The city, state, and/or country of the location
 * @property lastVisitDate The date of the last visit as a formatted string
 * @property rating A rating from 0.0 to 5.0
 * @property imageResId The drawable resource ID for the location image
 * @property category The category of the location (e.g., "Beach", "Park", "Urban")
 * @property wouldVisitAgain Whether the user would visit this location again
 * @property bestSeason The best season to visit (e.g., "Summer", "Autumn", "Winter", "Spring")
 */
data class Location(
    val name: String,
    val cityStateCountry: String,
    val lastVisitDate: String,
    val rating: Float,
    val imageResId: Int,
    val category: String = "Park",
    val wouldVisitAgain: Boolean = true,
    val bestSeason: String = "Summer"
) : Parcelable {

    /**
     * Constructs a Location from a Parcel, reading fields in the same order they were written.
     */
    constructor(parcel: Parcel) : this(
        name = parcel.readString() ?: "",
        cityStateCountry = parcel.readString() ?: "",
        lastVisitDate = parcel.readString() ?: "",
        rating = parcel.readFloat(),
        imageResId = parcel.readInt(),
        category = parcel.readString() ?: "Park",
        wouldVisitAgain = parcel.readByte() != 0.toByte(),
        bestSeason = parcel.readString() ?: "Summer"
    )

    /**
     * Writes the object's data to a Parcel for transfer between components.
     */
    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(name)
        parcel.writeString(cityStateCountry)
        parcel.writeString(lastVisitDate)
        parcel.writeFloat(rating)
        parcel.writeInt(imageResId)
        parcel.writeString(category)
        parcel.writeByte(if (wouldVisitAgain) 1 else 0)
        parcel.writeString(bestSeason)
    }

    override fun describeContents(): Int = 0

    companion object CREATOR : Parcelable.Creator<Location> {
        override fun createFromParcel(parcel: Parcel): Location = Location(parcel)
        override fun newArray(size: Int): Array<Location?> = arrayOfNulls(size)
    }
}
