package com.example.newforme;

import java.util.ArrayList;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import com.example.newforme.R;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import java.util.List;
import android.view.View;

/**
 * Adapter class that connects RecyclerView with movie data list.
 * Manages ViewHolder creation and data binding for each list item.
 */
public class MovieAdapter extends RecyclerView.Adapter<MovieViewHolder> {
    private List<Movie> movies;

    /**
     * Gets a copy of current movie list to prevent external modification
     * @return Current list of movies
     */
    public List<Movie> getMovies() {
        return new ArrayList<>(movies);
    }

    /**
     * Updates the entire dataset and refreshes the RecyclerView
     * @param newMovies New list of movies to display
     */
    public void updateMovies(List<Movie> newMovies) {
        this.movies = (newMovies != null) ? new ArrayList<>(newMovies) : new ArrayList<>();
        notifyDataSetChanged();
    }

    /**
     * Returns total number of movie items in the list
     * @return Item count
     */
    @Override
    public int getItemCount() {
        return movies.size();
    }

    /**
     * Binds movie data to the ViewHolder at specified position
     * @param holder The ViewHolder to bind data
     * @param position The position of the item in the list
     */
    @Override
    public void onBindViewHolder(@NonNull MovieViewHolder holder, int position) {
        Movie movie = movies.get(position);
        holder.bind(movie);
    }

    /**
     * Creates new ViewHolder for each list item
     * @param parent The parent view group
     * @param viewType The view type of the new view
     * @return A new MovieViewHolder instance
     */
    @NonNull
    @Override
    public MovieViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_movie, parent, false);
        return new MovieViewHolder(view);
    }

    /**
     * Constructor with initial movie data
     * @param movies Initial list of movies to display
     */
    public MovieAdapter(List<Movie> movies) {
        this.movies = (movies != null) ? movies : new ArrayList<>();
    }

    /**
     * Default constructor initializing an empty movie list
     */
    public MovieAdapter(){
        this.movies = new ArrayList<>();
    }
}