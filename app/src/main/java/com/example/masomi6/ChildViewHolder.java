package com.example.masomi6;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class ChildViewHolder extends RecyclerView.ViewHolder {
    ImageView image;
    TextView text;

    public ChildViewHolder(@NonNull View itemView) {
        super(itemView);
        image = itemView.findViewById(R.id.imageview_item);
        text = itemView.findViewById(R.id.textview_item);
    }

    public void setItem(String name, int img) {
        text.setText(name);
        image.setImageResource(img);
    }
}