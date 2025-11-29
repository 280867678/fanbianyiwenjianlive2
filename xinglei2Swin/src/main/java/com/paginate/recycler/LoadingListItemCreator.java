package com.paginate.recycler;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;

public interface LoadingListItemCreator {
    public static final LoadingListItemCreator DEFAULT = new LoadingListItemCreator$1();

    void onBindViewHolder(ViewHolder viewHolder, int i);

    ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i);
}
