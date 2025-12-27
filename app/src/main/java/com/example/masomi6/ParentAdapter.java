package com.example.masomi6;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class ParentAdapter extends RecyclerView.Adapter<ParentViewHolder> {

    String[] categoryTitles = {"title 1:", "title 2:", "title 3:","title 4:","title 5:","title 6:","title 7:","title 8:","title 9:"};
    TempListItem tempListItem = new TempListItem();

    @NonNull
    @Override
    public ParentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.recyclerview_item_parent, parent, false);
        return new ParentViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ParentViewHolder holder, int position) {
        holder.setData(categoryTitles[position], tempListItem.getName(), tempListItem.getAvatar());
    }

    @Override
    public int getItemCount() {
        return categoryTitles.length;
    }
}