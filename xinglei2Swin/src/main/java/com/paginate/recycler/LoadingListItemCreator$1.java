package com.paginate.recycler;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.paginate.R;

class LoadingListItemCreator$1 implements LoadingListItemCreator {
    public void onBindViewHolder(ViewHolder viewHolder, int i) {
    }

    LoadingListItemCreator$1() {
    }

    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new ViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.loading_row, viewGroup, false)) {
        };
    }
}
