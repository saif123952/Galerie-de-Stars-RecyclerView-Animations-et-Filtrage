package com.example.lab7.adapters;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;
import com.example.lab7.R;
import com.example.lab7.entities.Celebrity;
import com.example.lab7.services.CelebrityManager;

import java.util.ArrayList;
import java.util.List;

public class CelebrityAdapter extends RecyclerView.Adapter<CelebrityAdapter.CelebrityViewHolder> implements Filterable {

    private List<Celebrity> sourceData;
    private List<Celebrity> displayData;
    private Context mContext;
    private CustomFilter searchFilter;

    public CelebrityAdapter(Context context, List<Celebrity> data) {
        this.mContext = context;
        this.sourceData = data;
        this.displayData = new ArrayList<>(data);
        this.searchFilter = new CustomFilter();
    }

    @NonNull
    @Override
    public CelebrityViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View row = LayoutInflater.from(mContext).inflate(R.layout.item_celebrity, parent, false);
        final CelebrityViewHolder holder = new CelebrityViewHolder(row);

        row.setOnClickListener(v -> {
            View popupView = LayoutInflater.from(mContext).inflate(R.layout.dialog_edit_celebrity, null);
            
            ImageView dialogImg = popupView.findViewById(R.id.dialog_img_celebrity);
            RatingBar dialogBar = popupView.findViewById(R.id.dialog_rb_score);
            TextView dialogRef = popupView.findViewById(R.id.dialog_ref_id);
            TextView dialogName = popupView.findViewById(R.id.dialog_txt_name);

            Celebrity selected = displayData.get(holder.getAdapterPosition());
            
            dialogName.setText(selected.getFullName());
            dialogRef.setText(String.valueOf(selected.getRef()));
            dialogBar.setRating(selected.getScore());
            
            Glide.with(mContext).load(selected.getPicture()).into(dialogImg);

            new AlertDialog.Builder(mContext)
                    .setTitle("Update Rating")
                    .setMessage("How much do you like " + selected.getFullName() + "?")
                    .setView(popupView)
                    .setPositiveButton("Save", (dialog, which) -> {
                        float newScore = dialogBar.getRating();
                        selected.setScore(newScore);
                        CelebrityManager.getInstance().modify(selected);
                        notifyItemChanged(holder.getAdapterPosition());
                    })
                    .setNegativeButton("Cancel", null)
                    .show();
        });

        return holder;
    }

    @Override
    public void onBindViewHolder(@NonNull CelebrityViewHolder holder, int position) {
        Celebrity celeb = displayData.get(position);
        holder.nameTxt.setText(celeb.getFullName().toUpperCase());
        holder.scoreBar.setRating(celeb.getScore());
        holder.refTxt.setText(String.valueOf(celeb.getRef()));

        Glide.with(mContext)
                .load(celeb.getPicture())
                .apply(new RequestOptions().centerCrop())
                .into(holder.celebImg);
    }

    @Override
    public int getItemCount() {
        return displayData.size();
    }

    @Override
    public Filter getFilter() {
        return searchFilter;
    }

    public static class CelebrityViewHolder extends RecyclerView.ViewHolder {
        ImageView celebImg;
        TextView nameTxt, refTxt;
        RatingBar scoreBar;

        public CelebrityViewHolder(@NonNull View itemView) {
            super(itemView);
            celebImg = itemView.findViewById(R.id.img_celebrity);
            nameTxt = itemView.findViewById(R.id.txt_celebrity_name);
            scoreBar = itemView.findViewById(R.id.rb_celebrity_score);
            refTxt = itemView.findViewById(R.id.txt_ref_id);
        }
    }

    private class CustomFilter extends Filter {
        @Override
        protected FilterResults performFiltering(CharSequence constraint) {
            List<Celebrity> resultsList = new ArrayList<>();
            if (constraint == null || constraint.length() == 0) {
                resultsList.addAll(sourceData);
            } else {
                String pattern = constraint.toString().toLowerCase().trim();
                for (Celebrity c : sourceData) {
                    if (c.getFullName().toLowerCase().contains(pattern)) {
                        resultsList.add(c);
                    }
                }
            }
            FilterResults results = new FilterResults();
            results.values = resultsList;
            results.count = resultsList.size();
            return results;
        }

        @Override
        protected void publishResults(CharSequence constraint, FilterResults results) {
            displayData.clear();
            displayData.addAll((List<Celebrity>) results.values);
            notifyDataSetChanged();
        }
    }
}
