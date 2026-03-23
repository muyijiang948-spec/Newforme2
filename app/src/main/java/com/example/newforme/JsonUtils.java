package com.example.newforme;

import java.util.List;
import android.content.Context;
import org.json.JSONObject;
import java.io.InputStream;
import android.util.Log;
import org.json.JSONArray;
import java.io.BufferedReader;
import java.util.ArrayList;
import org.json.JSONException;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 * Utility class for loading and parsing movie data from a local JSON file.
 * Handles data validation and error handling to ensure app stability.
 */
public class JsonUtils {
    private static final String TAG = "JSONUtils";

    /**
     * Loads and parses movie data from the raw JSON resource file.
     * @param context The context to access application resources
     * @return A list of valid Movie objects
     */
    public static List<Movie> loadMoviesFromJson(Context context) {
        List<Movie> movies = new ArrayList<>();
        try {
            // Open and read the JSON file from the raw resources
            InputStream inputStream = context.getResources().openRawResource(R.raw.movies);
            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
            StringBuilder stringBuilder = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                stringBuilder.append(line);
            }
            reader.close();

            // Convert the read data to a JSON Array
            String jsonString = stringBuilder.toString();
            JSONArray jsonArray = new JSONArray(jsonString);
            Log.d(TAG, "Found " + jsonArray.length() + " entries in JSON");

            // Parse each movie object in the array
            for (int i = 0; i < jsonArray.length(); i++) {
                try {
                    JSONObject jsonObject = jsonArray.getJSONObject(i);
                    Movie movie = parseMovie(jsonObject, i);
                    if (movie != null) {
                        movies.add(movie);
                    }
                } catch (Exception e) {
                    Log.e(TAG, "Error parsing movie at index " + i + ": " + e.getMessage());
                }
            }
        } catch (Exception e) {
            Log.e(TAG, "Error loading JSON: " + e.getMessage());
        }
        return movies;
    }

    /**
     * Parses a single JSONObject into a Movie object with validation.
     * @param json The JSONObject to parse
     * @param index The index in the array for logging purposes
     * @return A valid Movie object or null if validation fails
     * @throws JSONException If there's an error parsing the JSON
     */
    private static Movie parseMovie(JSONObject json, int index) throws JSONException {
        // Check if the JSON object is empty
        if (json.length() == 0) {
            Log.w(TAG, "Empty object at index " + index);
            return null;
        }

        // Validate required title field
        if (!json.has("title") || json.isNull("title")) {
            Log.w(TAG, "Missing title at index " + index);
            return null;
        }
        String title = json.getString("title");

        // Validate and parse year (supports Integer, String, and Double types)
        if (!json.has("year") || json.isNull("year")) {
            Log.w(TAG, "Missing year at index " + index);
            return null;
        }

        Integer year = null;
        Object yearObj = json.get("year");
        try {
            if (yearObj instanceof Integer) {
                year = (Integer) yearObj;
            } else if (yearObj instanceof String) {
                year = Integer.parseInt((String) yearObj);
            } else if (yearObj instanceof Double) {
                double d = (double) yearObj;
                if (d == Math.floor(d)) {
                    year = (int) d;
                } else {
                    Log.w(TAG, "Non-integer year for: " + title);
                    return null;
                }
            }

            if (year != null && year < 0) {
                Log.w(TAG, "Negative year for: " + title);
                return null;
            }
        } catch (NumberFormatException e) {
            Log.w(TAG, "Invalid year format for: " + title);
            return null;
        }

        // Parse genre (uses "Unknown" as default)
        String genre = json.has("genre") && !json.isNull("genre")
                ? json.getString("genre")
                : "Unknown";

        // Parse poster image path
        String poster = json.has("poster") && !json.isNull("poster")
                ? json.getString("poster")
                : null;

        // Create and return the Movie object (handles constructor validation)
        try {
            return new Movie(title, year, genre, poster);
        } catch (IllegalArgumentException e) {
            Log.w(TAG, "Invalid data for " + title + ": " + e.getMessage());
            return null;
        }
    }
}