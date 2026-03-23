package com.example.newforme;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.newforme.R;

/**
 * ViewHolder for displaying movie items in RecyclerView.
 * Caches view references to enable efficient recycling and smooth scrolling.
 */
public class MovieViewHolder extends RecyclerView.ViewHolder {
    private final ImageView posterImageView;
    private final TextView titleTextView;
    private final TextView yearTextView;
    private final TextView genreTextView;

    /**
     * Constructor that initializes all view references from the item layout.
     * @param itemView The inflated view of a single list item
     */
    public MovieViewHolder(@NonNull View itemView) {
        super(itemView);
        posterImageView = itemView.findViewById(R.id.posterImageView);
        titleTextView = itemView.findViewById(R.id.titleTextView);
        yearTextView = itemView.findViewById(R.id.yearTextView);
        genreTextView = itemView.findViewById(R.id.genreTextView);
    }

    /**
     * Binds movie data to the corresponding view elements.
     * @param movie The Movie object containing data to display
     */
    public void bind(Movie movie){
        if (movie == null) {
            return;
        }

        // Bind movie title
        titleTextView.setText(movie.getTitle());

        // Bind release year, show "Unknown" if null
        yearTextView.setText(movie.getYear() != null ? String.valueOf(movie.getYear()) : "Unknown");

        // Bind movie genre
        genreTextView.setText(movie.getGenre());

        // Set default placeholder for the poster image
        posterImageView.setBackgroundResource(R.drawable.placeholder_poster);
    }
}