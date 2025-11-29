package com.seven.movie.commonres.adapter;

import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import java.util.ArrayList;
import java.util.List;

public abstract class RefreshAdapterWrapper<T> extends Adapter<ViewHolder> {
    protected List<T> mData = new ArrayList();

    public void setData(List<T> list) {
        this.mData.clear();
        this.mData.addAll(list);
        notifyDataSetChanged();
    }

    public List<T> getmData() {
        return this.mData;
    }

    public void setNextPageData(List<T> list) {
        int size = this.mData.size();
        this.mData.addAll(list);
        notifyItemRangeInserted(size, list.size());
    }

    public void setNextPageData(List<T> list, boolean z) {
        int size = this.mData.size();
        if (z) {
            size++;
        }
        this.mData.addAll(list);
        notifyItemRangeInserted(size, list.size());
    }
}
