package com.example.lab07.adapter;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lab07.R;
import com.example.lab07.beans.Star;
import com.example.lab07.service.StarService;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class StarAdapter extends RecyclerView.Adapter<StarAdapter.StarViewHolder> implements Filterable {
    private final Context context;
    private final List<Star> allStars;
    private List<Star> visibleStars;

    public StarAdapter(Context context, List<Star> stars) {
        this.context = context;
        this.allStars = stars;
        this.visibleStars = new ArrayList<>(stars);
    }

    @NonNull
    @Override
    public StarViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.star_item, parent, false);
        return new StarViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull StarViewHolder holder, int position) {
        Star star = visibleStars.get(position);
        holder.id.setText(String.valueOf(star.getId()));
        holder.name.setText(star.getName());
        holder.image.setImageResource(star.getImageRes());
        holder.rating.setRating(star.getRating());
        holder.ratingLabel.setText(String.format(Locale.US, "%.1f / 5", star.getRating()));
        holder.itemView.setAlpha(0f);
        holder.itemView.animate().alpha(1f).translationY(0f).setDuration(260).start();

        holder.itemView.setOnClickListener(v -> showRatingDialog(star, holder.getAdapterPosition()));
    }

    private void showRatingDialog(Star star, int adapterPosition) {
        View popup = LayoutInflater.from(context).inflate(R.layout.star_edit_item, null, false);
        ImageView image = popup.findViewById(R.id.imgEditStar);
        TextView name = popup.findViewById(R.id.tvEditName);
        RatingBar ratingBar = popup.findViewById(R.id.ratingEdit);

        image.setImageResource(star.getImageRes());
        name.setText(star.getName());
        ratingBar.setRating(star.getRating());

        new AlertDialog.Builder(context)
                .setTitle("Update rating")
                .setView(popup)
                .setPositiveButton("Save", (dialog, which) -> {
                    star.setRating(ratingBar.getRating());
                    StarService.getInstance().update(star);
                    notifyItemChanged(adapterPosition);
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    @Override
    public int getItemCount() {
        return visibleStars.size();
    }

    @Override
    public Filter getFilter() {
        return new Filter() {
            @Override
            protected FilterResults performFiltering(CharSequence constraint) {
                String query = constraint == null ? "" : constraint.toString().toLowerCase().trim();
                List<Star> filtered = new ArrayList<>();
                if (query.isEmpty()) {
                    filtered.addAll(allStars);
                } else {
                    for (Star star : allStars) {
                        if (star.getName().toLowerCase().contains(query)) {
                            filtered.add(star);
                        }
                    }
                }

                FilterResults results = new FilterResults();
                results.values = filtered;
                return results;
            }

            @Override
            @SuppressWarnings("unchecked")
            protected void publishResults(CharSequence constraint, FilterResults results) {
                visibleStars = (List<Star>) results.values;
                notifyDataSetChanged();
            }
        };
    }

    static class StarViewHolder extends RecyclerView.ViewHolder {
        TextView id;
        ImageView image;
        TextView name;
        RatingBar rating;
        TextView ratingLabel;

        StarViewHolder(@NonNull View itemView) {
            super(itemView);
            id = itemView.findViewById(R.id.tvId);
            image = itemView.findViewById(R.id.imgStar);
            name = itemView.findViewById(R.id.tvName);
            rating = itemView.findViewById(R.id.rating);
            ratingLabel = itemView.findViewById(R.id.tvRatingLabel);
        }
    }
}
