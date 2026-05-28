package com.hugh101605079.pt2_wishyouwerehere

import android.os.Build
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.CheckBox
import android.widget.ImageView
import android.widget.RadioGroup
import android.widget.RatingBar
import android.widget.Spinner
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

/**
 * DetailActivity displays the full details of a selected location.
 * Receives a Location Parcelable from the launching Intent.
 *
 * Demonstrates a range of UI widgets:
 *  - ImageView, TextView (basic display)
 *  - RatingBar (non-TextView widget, set on creation)
 *  - Spinner (category selection)
 *  - CheckBox (would visit again)
 *  - RadioGroup/RadioButton (best season to visit)
 */
class DetailActivity : AppCompatActivity() {

    companion object {
        /** Intent extra key for the Location Parcelable */
        const val EXTRA_LOCATION = "extra_location"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        // Retrieve the Location Parcelable from the Intent
        val location = getLocationFromIntent() ?: run {
            finish() // Close if no data was passed
            return
        }

        // Populate all views with the location data
        bindLocationData(location)
    }

    /**
     * Extracts the Location Parcelable from the incoming Intent.
     * Handles both the deprecated and modern API depending on the SDK version.
     *
     * @return The Location object, or null if not found
     */
    private fun getLocationFromIntent(): Location? {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getParcelableExtra(EXTRA_LOCATION, Location::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra(EXTRA_LOCATION)
        }
    }

    /**
     * Binds all location data to the detail screen views.
     * Sets up the image, text fields, rating bar, spinner, checkbox, and radio group.
     *
     * @param location The Location data to display
     */
    private fun bindLocationData(location: Location) {
        // Image
        findViewById<ImageView>(R.id.detailImage).apply {
            setImageResource(location.imageResId)
            contentDescription = location.name
        }

        // Text fields
        findViewById<TextView>(R.id.detailName).text = location.name
        findViewById<TextView>(R.id.detailArea).text = location.cityStateCountry
        findViewById<TextView>(R.id.detailDate).text =
            getString(R.string.last_visited_label, location.lastVisitDate)

        // RatingBar — non-TextView widget showing correct value on creation
        findViewById<RatingBar>(R.id.detailRating).apply {
            rating = location.rating
            setIsIndicator(true)
        }

        // Spinner — populated with category options, set to the correct value
        setupCategorySpinner(location.category)

        // CheckBox — shows whether the user would visit again
        findViewById<CheckBox>(R.id.detailWouldVisitAgain).apply {
            isChecked = location.wouldVisitAgain
        }

        // RadioGroup — selects the best season based on the location data
        setupSeasonRadioGroup(location.bestSeason)
    }

    /**
     * Sets up the category Spinner with an array of options
     * and selects the correct one based on the location data.
     *
     * @param category The category string to select
     */
    private fun setupCategorySpinner(category: String) {
        val categories = resources.getStringArray(R.array.location_categories)
        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            categories
        ).apply {
            setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        }

        findViewById<Spinner>(R.id.detailCategorySpinner).apply {
            this.adapter = adapter
            // Set the spinner to the correct position matching the category
            val position = categories.indexOf(category)
            if (position >= 0) {
                setSelection(position)
            }
        }
    }

    /**
     * Sets up the season RadioGroup by checking the correct RadioButton
     * that matches the location's best season.
     *
     * @param bestSeason The season string to match
     */
    private fun setupSeasonRadioGroup(bestSeason: String) {
        val radioGroup = findViewById<RadioGroup>(R.id.detailSeasonGroup)

        // Map season strings to their corresponding RadioButton IDs
        val seasonToButtonId = mapOf(
            getString(R.string.season_summer) to R.id.radioSummer,
            getString(R.string.season_autumn) to R.id.radioAutumn,
            getString(R.string.season_winter) to R.id.radioWinter,
            getString(R.string.season_spring) to R.id.radioSpring
        )

        // Check the matching radio button
        seasonToButtonId[bestSeason]?.let { buttonId ->
            radioGroup.check(buttonId)
        }
    }
}
