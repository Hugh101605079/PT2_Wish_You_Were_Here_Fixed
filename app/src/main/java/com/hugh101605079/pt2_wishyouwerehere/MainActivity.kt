package com.hugh101605079.pt2_wishyouwerehere

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

/**
 * MainActivity displays a 2x2 grid of Melbourne-area locations.
 * Each location shows an image, title, and star rating.
 * Tapping a location navigates to DetailActivity with the data passed as a Parcelable.
 */
class MainActivity : AppCompatActivity() {

    /** List of locations stored in memory — not persisted to disk */
    private val locations: List<Location> by lazy { createLocations() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Bind each location card to its views using a helper function
        setupLocationCard(
            imageViewId = R.id.imageLocation1,
            titleViewId = R.id.titleLocation1,
            ratingBarId = R.id.ratingLocation1,
            location = locations[0]
        )
        setupLocationCard(
            imageViewId = R.id.imageLocation2,
            titleViewId = R.id.titleLocation2,
            ratingBarId = R.id.ratingLocation2,
            location = locations[1]
        )
        setupLocationCard(
            imageViewId = R.id.imageLocation3,
            titleViewId = R.id.titleLocation3,
            ratingBarId = R.id.ratingLocation3,
            location = locations[2]
        )
        setupLocationCard(
            imageViewId = R.id.imageLocation4,
            titleViewId = R.id.titleLocation4,
            ratingBarId = R.id.ratingLocation4,
            location = locations[3]
        )
    }

    /**
     * Binds a location's data to the image, title, and rating views,
     * and sets up a click listener to navigate to DetailActivity.
     *
     * @param imageViewId Resource ID of the ImageView
     * @param titleViewId Resource ID of the TextView for the title
     * @param ratingBarId Resource ID of the RatingBar
     * @param location The Location data object to display
     */
    private fun setupLocationCard(
        imageViewId: Int,
        titleViewId: Int,
        ratingBarId: Int,
        location: Location
    ) {
        val imageView = findViewById<ImageView>(imageViewId).apply {
            setImageResource(location.imageResId)
            contentDescription = location.name
        }

        findViewById<TextView>(titleViewId).apply {
            text = location.name
        }

        findViewById<RatingBar>(ratingBarId).apply {
            rating = location.rating
            setIsIndicator(true) // Read-only on the main screen
        }

        // Navigate to detail screen when the image is tapped
        imageView.setOnClickListener {
            navigateToDetail(location)
        }
    }

    /**
     * Launches DetailActivity, passing the selected location as a Parcelable extra.
     *
     * @param location The Location to display in the detail view
     */
    private fun navigateToDetail(location: Location) {
        val intent = Intent(this, DetailActivity::class.java).apply {
            putExtra(DetailActivity.EXTRA_LOCATION, location)
        }
        startActivity(intent)
    }

    /**
     * Creates the four Melbourne-area locations held in memory.
     * Uses string resources for location names and details.
     *
     * @return A list of four Location objects
     */
    private fun createLocations(): List<Location> {
        return listOf(
            Location(
                name = getString(R.string.location1_name),
                cityStateCountry = getString(R.string.location1_area),
                lastVisitDate = getString(R.string.location1_date),
                rating = 4.5f,
                imageResId = R.drawable.location1,
                category = getString(R.string.category_beach),
                wouldVisitAgain = true,
                bestSeason = getString(R.string.season_summer)
            ),
            Location(
                name = getString(R.string.location2_name),
                cityStateCountry = getString(R.string.location2_area),
                lastVisitDate = getString(R.string.location2_date),
                rating = 4.0f,
                imageResId = R.drawable.location2,
                category = getString(R.string.category_park),
                wouldVisitAgain = true,
                bestSeason = getString(R.string.season_spring)
            ),
            Location(
                name = getString(R.string.location3_name),
                cityStateCountry = getString(R.string.location3_area),
                lastVisitDate = getString(R.string.location3_date),
                rating = 3.5f,
                imageResId = R.drawable.location3,
                category = getString(R.string.category_urban),
                wouldVisitAgain = false,
                bestSeason = getString(R.string.season_winter)
            ),
            Location(
                name = getString(R.string.location4_name),
                cityStateCountry = getString(R.string.location4_area),
                lastVisitDate = getString(R.string.location4_date),
                rating = 5.0f,
                imageResId = R.drawable.location4,
                category = getString(R.string.category_nature),
                wouldVisitAgain = true,
                bestSeason = getString(R.string.season_summer)
            )
        )
    }
}
