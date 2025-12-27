package com.example.masomi6;

import android.app.Dialog;
import android.os.Bundle;
import android.view.Window;
import android.widget.Button;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class ActivityMain extends AppCompatActivity {

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button buttonOpen = findViewById(R.id.button_open_dialog);

        buttonOpen.setOnClickListener(v -> openRecyclerDialog());
    }

    private void openRecyclerDialog() {
        Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.dialog_recyclerview);
        dialog.setCancelable(true);

        RecyclerView recyclerViewParent = dialog.findViewById(R.id.recyclerview_parent_dialog);
        recyclerViewParent.setLayoutManager(
                new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)
        );
        ParentAdapter adapter = new ParentAdapter();
        recyclerViewParent.setAdapter(adapter);

        if (dialog.getWindow() != null) {
            dialog.getWindow().setLayout(
                    RecyclerView.LayoutParams.MATCH_PARENT,
                    RecyclerView.LayoutParams.MATCH_PARENT
            );
        }


        dialog.show();
    }
}