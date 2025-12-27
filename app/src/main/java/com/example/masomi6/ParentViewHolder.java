package com.example.masomi6;

import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class ParentViewHolder extends RecyclerView.ViewHolder {

    TextView textview_title;
    RecyclerView recyclerview_child;

    public ParentViewHolder(@NonNull View itemView) {
        super(itemView);
        textview_title = itemView.findViewById(R.id.textview_title);
        recyclerview_child = itemView.findViewById(R.id.recyclerview_child);
    }

    public void setData(String title, String[] names, int[] images) {
        textview_title.setText(title);
        LinearLayoutManager layoutManager = new LinearLayoutManager(
                itemView.getContext(),
                LinearLayoutManager.HORIZONTAL,
                false
        );
        recyclerview_child.setLayoutManager(layoutManager);
        ChildAdapter adapter = new ChildAdapter(names, images);
        recyclerview_child.setAdapter(adapter);
    }
}